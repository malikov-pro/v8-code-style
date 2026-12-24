/*******************************************************************************
 * Copyright (C) 2025, 1C-Soft LLC and others.
 *
 * This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License 2.0
 * which is available at https://www.eclipse.org/legal/epl-2.0/
 *
 * SPDX-License-Identifier: EPL-2.0
 *
 * Contributors:
 *     1C-Soft LLC - initial API and implementation
 *******************************************************************************/
package com.e1c.v8codestyle.bsl.check;

import static com._1c.g5.v8.dt.bsl.model.BslPackage.Literals.METHOD;

import java.util.LinkedList;

import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.EcoreUtil2;
import org.eclipse.xtext.nodemodel.ILeafNode;
import org.eclipse.xtext.nodemodel.INode;
import org.eclipse.xtext.nodemodel.util.NodeModelUtils;

import com._1c.g5.v8.dt.bsl.model.EmptyStatement;
import com._1c.g5.v8.dt.bsl.model.LabeledStatement;
import com._1c.g5.v8.dt.bsl.model.Method;
import com._1c.g5.v8.dt.bsl.model.Preprocessor;
import com._1c.g5.v8.dt.bsl.model.ReturnStatement;
import com._1c.g5.v8.dt.bsl.model.SimpleStatement;
import com._1c.g5.v8.dt.bsl.model.Statement;
import com.e1c.g5.v8.dt.check.BslDirectLocationIssue;
import com.e1c.g5.v8.dt.check.CheckComplexity;
import com.e1c.g5.v8.dt.check.DirectLocation;
import com.e1c.g5.v8.dt.check.ICheckParameters;
import com.e1c.g5.v8.dt.check.Issue;
import com.e1c.g5.v8.dt.check.components.ModuleTopObjectNameFilterExtension;
import com.e1c.g5.v8.dt.check.settings.IssueSeverity;
import com.e1c.g5.v8.dt.check.settings.IssueType;
import com.e1c.v8codestyle.check.CommonSenseCheckExtension;
import com.e1c.v8codestyle.internal.bsl.BslPlugin;

/**
 * Checks in method missing semicolon
 *
 *  @author Ivan Sergeev
 */
public class SemicolonMissingCheck
    extends AbstractModuleStructureCheck
{
    private static final String CHECK_ID = "semicolon-missing"; //$NON-NLS-1$

    private static String charSemicolon = ";"; //$NON-NLS-1$

    @Override
    public String getCheckId()
    {
        return CHECK_ID;
    }

    @Override
    protected void configureCheck(CheckConfigurer builder)
    {
        builder.title(Messages.SemicolonMissingCheck_Title)
            .description(Messages.SemicolonMissingCheck_Description)
            .complexity(CheckComplexity.NORMAL)
            .severity(IssueSeverity.MINOR)
            .issueType(IssueType.CODE_STYLE)
            .extension(new ModuleTopObjectNameFilterExtension())
            .extension(new CommonSenseCheckExtension(getCheckId(), BslPlugin.PLUGIN_ID))
            .module()
            .checkedObjectType(METHOD);
    }

    @Override
    protected void check(Object object, ResultAcceptor resultAcceptor, ICheckParameters parameters,
        IProgressMonitor monitor)
    {
        Method method = (Method)object;

        for (Statement statement : EcoreUtil2.getAllContentsOfType(method, Statement.class))
        {
            if (statement instanceof EmptyStatement
                || statement instanceof Preprocessor
                || isInnerLabeledStatement(statement))
            {
                continue;
            }

            INode node = NodeModelUtils.findActualNodeFor(statement);
            if (node == null)
            {
                continue;
            }

            if (!isTerminatedBySemicolon(node))
            {
                resolveAddIssue(node, statement, resultAcceptor);
            }
        }
    }

    private static boolean isInnerLabeledStatement(Statement statement)
    {
        return statement.eContainer() instanceof LabeledStatement labeled
            && labeled.getStatement() == statement;
    }

    private static boolean isTerminatedBySemicolon(INode node)
    {
        ILeafNode lastLeaf = null;
        for (INode child : node.getAsTreeIterable())
        {
            if (child instanceof ILeafNode leaf && !leaf.isHidden())
            {
                lastLeaf = leaf;
            }
        }
        if (lastLeaf != null && charSemicolon.equals(lastLeaf.getText()))
        {
            return true;
        }

        ILeafNode nextLeaf = findNextSignificantLeaf(node);
        return nextLeaf != null && charSemicolon.equals(nextLeaf.getText());
    }

    private static ILeafNode findNextSignificantLeaf(INode node)
    {
        INode current = node;
        while (current != null && current.getNextSibling() == null)
        {
            current = current.getParent();
        }
        if (current == null)
        {
            return null;
        }

        for (INode sibling = current.getNextSibling(); sibling != null; sibling = sibling.getNextSibling())
        {
            for (INode child : sibling.getAsTreeIterable())
            {
                if (child instanceof ILeafNode leaf && !leaf.isHidden())
                {
                    return leaf;
                }
            }
        }
        return null;
    }

    private static void resolveAddIssue(INode node, EObject eObject, ResultAcceptor resultAcceptor)
    {
        if (eObject instanceof SimpleStatement || eObject instanceof ReturnStatement)
        {
            resultAcceptor.addIssue(Messages.SemicolonMissingCheck_Issue, eObject);
            return;
        }
        LinkedList<ILeafNode> allLeafNodes = new LinkedList<>();
        node.getLeafNodes().forEach(allLeafNodes::add);
        ILeafNode lastNode = allLeafNodes.pollLast();

        if (lastNode == null)
        {
            return;
        }
        DirectLocation directLocation =
            new DirectLocation(lastNode.getOffset(), lastNode.getLength(), lastNode.getStartLine(), eObject);

        Issue issue = new BslDirectLocationIssue(Messages.SemicolonMissingCheck_Issue, directLocation);

        resultAcceptor.addIssue(issue);
    }
}
