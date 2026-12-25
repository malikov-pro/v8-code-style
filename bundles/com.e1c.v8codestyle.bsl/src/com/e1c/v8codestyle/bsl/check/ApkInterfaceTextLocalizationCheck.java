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
 *     malikov-pro - port of the APK check АПК_00487
 *******************************************************************************/
package com.e1c.v8codestyle.bsl.check;

import static com._1c.g5.v8.dt.bsl.model.BslPackage.Literals.INVOCATION;

import java.util.ArrayList;
import java.util.List;

import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.EcoreUtil2;

import com._1c.g5.v8.dt.bsl.model.Conditional;
import com._1c.g5.v8.dt.bsl.model.Expression;
import com._1c.g5.v8.dt.bsl.model.Invocation;
import com._1c.g5.v8.dt.bsl.model.StaticFeatureAccess;
import com._1c.g5.v8.dt.bsl.model.StringLiteral;
import com._1c.g5.v8.dt.bsl.model.util.BslUtil;
import com.e1c.g5.v8.dt.check.CheckComplexity;
import com.e1c.g5.v8.dt.check.ICheckParameters;
import com.e1c.g5.v8.dt.check.components.BasicCheck;
import com.e1c.g5.v8.dt.check.settings.IssueSeverity;
import com.e1c.g5.v8.dt.check.settings.IssueType;
import com.e1c.v8codestyle.check.CommonSenseCheckExtension;
import com.e1c.v8codestyle.internal.bsl.BslPlugin;

/**
 * Checks interface text localization pitfalls: a localizable {@code НСтр} call
 * used as a logical condition, and a localized string consisting only of
 * non-localizable characters.
 * <p>
 * Narrow port of the APK check АПК_00487 (standard 764). The remaining APK
 * aspects of the rule (explicit language code, unlocalized visible strings)
 * are not part of this port.
 */
public class ApkInterfaceTextLocalizationCheck
    extends BasicCheck
{

    /** Check id (apk-NNNNN prefix is the APK rule code). */
    public static final String CHECK_ID = "apk-00487-interface-text-localization"; //$NON-NLS-1$

    @Override
    public String getCheckId()
    {
        return CHECK_ID;
    }

    @Override
    protected void configureCheck(CheckConfigurer builder)
    {
        builder.title(Messages.ApkInterfaceTextLocalizationCheck_title)
            .description(Messages.ApkInterfaceTextLocalizationCheck_description)
            .complexity(CheckComplexity.NORMAL)
            .severity(IssueSeverity.MINOR)
            .issueType(IssueType.CODE_STYLE)
            .extension(new CommonSenseCheckExtension(getCheckId(), BslPlugin.PLUGIN_ID))
            .module()
            .checkedObjectType(INVOCATION);
    }

    @Override
    protected void check(Object object, ResultAcceptor resultAceptor, ICheckParameters parameters,
        IProgressMonitor monitor)
    {
        if (monitor.isCanceled() || !(object instanceof Invocation call) || !isNStr(call))
        {
            return;
        }
        if (isInCondition(call))
        {
            resultAceptor.addIssue(Messages.ApkInterfaceTextLocalizationCheck_in_condition);
        }
        if (!call.getParams().isEmpty() && call.getParams().get(0) instanceof StringLiteral literal)
        {
            List<String> texts = localizedTexts(literal);
            if (!texts.isEmpty() && texts.stream().noneMatch(ApkInterfaceTextLocalizationCheck::hasLetter))
            {
                resultAceptor.addIssue(Messages.ApkInterfaceTextLocalizationCheck_not_localizable,
                    call.getParams().get(0));
            }
        }
    }

    private static boolean isNStr(Invocation call)
    {
        return call.getMethodAccess() instanceof StaticFeatureAccess access
            && ("НСтр".equalsIgnoreCase(access.getName()) || "NStr".equalsIgnoreCase(access.getName())); //$NON-NLS-1$ //$NON-NLS-2$
    }

    private static boolean isInCondition(Invocation call)
    {
        for (EObject parent = call.eContainer(); parent != null; parent = parent.eContainer())
        {
            if (parent instanceof Conditional conditional && conditional.getPredicate() != null)
            {
                Expression predicate = conditional.getPredicate();
                return predicate == call || EcoreUtil2.isAncestor(predicate, call);
            }
        }
        return false;
    }

    private static boolean hasLetter(String text)
    {
        for (int i = 0; i < text.length(); i++)
        {
            if (Character.isLetter(text.charAt(i)))
            {
                return true;
            }
        }
        return false;
    }

    /**
     * Extracts quoted message texts from the {@code lang='text'} entries of an
     * {@code НСтр} string literal.
     */
    private static List<String> localizedTexts(StringLiteral literal)
    {
        List<String> lines = BslUtil.getStringLiteralContent(literal, false);
        StringBuilder content = new StringBuilder();
        for (String line : lines)
        {
            if (line != null)
            {
                if (content.length() > 0)
                {
                    content.append('\n');
                }
                content.append(line);
            }
        }
        String text = content.toString();
        List<String> result = new ArrayList<>();
        int index = 0;
        while (index < text.length())
        {
            int equals = text.indexOf('=', index);
            if (equals < 0)
            {
                break;
            }
            int i = equals + 1;
            while (i < text.length() && Character.isWhitespace(text.charAt(i)))
            {
                i++;
            }
            if (i >= text.length() || (text.charAt(i) != '\'' && text.charAt(i) != '"'))
            {
                index = equals + 1;
                continue;
            }
            char quote = text.charAt(i);
            i++;
            StringBuilder value = new StringBuilder();
            while (i < text.length())
            {
                char c = text.charAt(i);
                if (c == quote)
                {
                    if (i + 1 < text.length() && text.charAt(i + 1) == quote)
                    {
                        value.append(quote);
                        i += 2;
                        continue;
                    }
                    i++;
                    break;
                }
                value.append(c);
                i++;
            }
            result.add(value.toString());
            index = i;
        }
        return result;
    }
}
