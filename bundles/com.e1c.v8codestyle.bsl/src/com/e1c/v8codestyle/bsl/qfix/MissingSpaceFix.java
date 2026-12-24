/*******************************************************************************
 * Copyright (C) 2026, malikov-pro and others.
 *
 * This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License 2.0
 * which is available at https://www.eclipse.org/legal/epl-2.0/
 *
 * SPDX-License-Identifier: EPL-2.0
 *
 * Contributors:
 *     malikov-pro - quick fix for the ported BSL LS diagnostic MissingSpace
 *******************************************************************************/
package com.e1c.v8codestyle.bsl.qfix;

import org.eclipse.jface.text.BadLocationException;
import org.eclipse.text.edits.InsertEdit;
import org.eclipse.text.edits.TextEdit;
import org.eclipse.xtext.resource.XtextResource;
import org.eclipse.xtext.validation.Issue;

import com.e1c.g5.v8.dt.bsl.check.qfix.IXtextBslModuleFixModel;
import com.e1c.g5.v8.dt.bsl.check.qfix.SingleVariantXtextBslModuleFix;
import com.e1c.g5.v8.dt.check.qfix.components.QuickFix;
import com.e1c.v8codestyle.internal.bsl.BslPlugin;

/**
 * Quick fix для проверки «Отсутствует пробел»: вставляет пробел перед знаком
 * или после него — по стороне, указанной в сообщении замечания.
 *
 * @author malikov-pro
 */
@QuickFix(checkId = "missing-space", supplierId = BslPlugin.PLUGIN_ID)
public class MissingSpaceFix
    extends SingleVariantXtextBslModuleFix
{

    private static final String OPERATORS = "=<>!%+-*/,;"; //$NON-NLS-1$

    @Override
    protected void configureFix(FixConfigurer configurer)
    {
        configurer.interactive(true)
            .description(Messages.MissingSpaceFix_Description)
            .details(Messages.MissingSpaceFix_Details);
    }

    @Override
    protected TextEdit fixIssue(XtextResource state, IXtextBslModuleFixModel model) throws BadLocationException
    {
        Issue issue = model.getIssue();
        if (issue == null || issue.getOffset() == null || issue.getLength() == null)
        {
            return null;
        }
        int offset = issue.getOffset();
        int length = Math.max(1, issue.getLength());
        String token = model.getDocument().get(offset, length).strip();
        if (token.isEmpty() || !OPERATORS.contains(token))
        {
            return null;
        }
        String message = issue.getMessage();
        boolean left = message != null
            && (message.contains("слева") || message.toLowerCase().contains("to the left")); //$NON-NLS-1$ //$NON-NLS-2$
        if (left)
        {
            if (offset == 0 || Character.isWhitespace(model.getDocument().getChar(offset - 1)))
            {
                return null;
            }
            return new InsertEdit(offset, " "); //$NON-NLS-1$
        }
        int after = offset + length;
        if (after >= model.getDocument().getLength() || Character.isWhitespace(model.getDocument().getChar(after)))
        {
            return null;
        }
        return new InsertEdit(after, " "); //$NON-NLS-1$
    }
}
