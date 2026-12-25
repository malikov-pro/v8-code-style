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
 *     malikov-pro - port of the APK check АПК_00310
 *******************************************************************************/
package com.e1c.v8codestyle.bsl.check;

import static com._1c.g5.v8.dt.bsl.model.BslPackage.Literals.INVOCATION;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.EcoreUtil2;

import com._1c.g5.v8.dt.bsl.model.Expression;
import com._1c.g5.v8.dt.bsl.model.Invocation;
import com._1c.g5.v8.dt.bsl.model.StringLiteral;
import com._1c.g5.v8.dt.bsl.model.StaticFeatureAccess;
import com._1c.g5.v8.dt.bsl.model.util.BslUtil;
import com.e1c.g5.v8.dt.check.CheckComplexity;
import com.e1c.g5.v8.dt.check.ICheckParameters;
import com.e1c.g5.v8.dt.check.components.BasicCheck;
import com.e1c.g5.v8.dt.check.settings.IssueSeverity;
import com.e1c.g5.v8.dt.check.settings.IssueType;
import com.e1c.v8codestyle.check.CommonSenseCheckExtension;
import com.e1c.v8codestyle.internal.bsl.BslPlugin;

/**
 * Checks localization of the event name and comment arguments of the global
 * {@code ЗаписьЖурналаРегистрации} / {@code WriteLogEvent} call.
 * <p>
 * Narrow port of the APK check АПК_00310 (standard 784): string literals in the
 * event name and comment must be wrapped into {@code НСтр}; the event name must
 * not contain a space after a dot. Data flow through variables/functions is not
 * analyzed and remains with {@code usage-write-log-event} for the other aspects.
 */
public class ApkLogEventLocalizationCheck
    extends BasicCheck
{

    /** Check id (apk-NNNNN prefix is the APK rule code). */
    public static final String CHECK_ID = "apk-00310-log-event-localization"; //$NON-NLS-1$

    private static final Pattern DOT_SPACE = Pattern.compile("\\.\\s"); //$NON-NLS-1$

    @Override
    public String getCheckId()
    {
        return CHECK_ID;
    }

    @Override
    protected void configureCheck(CheckConfigurer builder)
    {
        builder.title(Messages.ApkLogEventLocalizationCheck_title)
            .description(Messages.ApkLogEventLocalizationCheck_description)
            .complexity(CheckComplexity.NORMAL)
            .severity(IssueSeverity.MINOR)
            .issueType(IssueType.WARNING)
            .extension(new CommonSenseCheckExtension(getCheckId(), BslPlugin.PLUGIN_ID))
            .module()
            .checkedObjectType(INVOCATION);
    }

    @Override
    protected void check(Object object, ResultAcceptor resultAceptor, ICheckParameters parameters,
        IProgressMonitor monitor)
    {
        if (monitor.isCanceled() || !(object instanceof Invocation call) || !isLogCall(call))
        {
            return;
        }
        List<Expression> params = call.getParams();
        if (!params.isEmpty())
        {
            Expression eventName = params.get(0);
            if (hasLiteralOutsideNStr(eventName))
            {
                resultAceptor.addIssue(Messages.ApkLogEventLocalizationCheck_event_not_localized);
            }
            if (hasDotSpaceLiteral(eventName))
            {
                resultAceptor.addIssue(Messages.ApkLogEventLocalizationCheck_space_after_dot);
            }
        }
        if (params.size() > 4)
        {
            Expression comment = params.get(4);
            if (hasLiteralOutsideNStr(comment))
            {
                resultAceptor.addIssue(Messages.ApkLogEventLocalizationCheck_comment_not_localized);
            }
        }
    }

    private static boolean isLogCall(Invocation call)
    {
        return call.getMethodAccess() instanceof StaticFeatureAccess access
            && ("ЗаписьЖурналаРегистрации".equalsIgnoreCase(access.getName()) //$NON-NLS-1$
                || "WriteLogEvent".equalsIgnoreCase(access.getName())); //$NON-NLS-1$
    }

    private static boolean hasLiteralOutsideNStr(Expression expression)
    {
        for (StringLiteral literal : stringLiterals(expression))
        {
            if (!isInsideNStr(literal))
            {
                return true;
            }
        }
        return false;
    }

    private static boolean hasDotSpaceLiteral(Expression expression)
    {
        for (StringLiteral literal : stringLiterals(expression))
        {
            String content = literalContent(literal);
            if (DOT_SPACE.matcher(content).find())
            {
                return true;
            }
        }
        return false;
    }

    private static List<StringLiteral> stringLiterals(Expression expression)
    {
        List<StringLiteral> result = new ArrayList<>();
        if (expression instanceof StringLiteral literal)
        {
            result.add(literal);
        }
        result.addAll(EcoreUtil2.getAllContentsOfType(expression, StringLiteral.class));
        return result;
    }

    private static boolean isInsideNStr(EObject object)
    {
        for (EObject parent = object.eContainer(); parent != null; parent = parent.eContainer())
        {
            if (parent instanceof Invocation invocation && isNStr(invocation))
            {
                return true;
            }
        }
        return false;
    }

    private static boolean isNStr(Invocation call)
    {
        return call.getMethodAccess() instanceof StaticFeatureAccess access
            && ("НСтр".equalsIgnoreCase(access.getName()) || "NStr".equalsIgnoreCase(access.getName())); //$NON-NLS-1$ //$NON-NLS-2$
    }

    private static String literalContent(StringLiteral literal)
    {
        List<String> lines = BslUtil.getStringLiteralContent(literal, false);
        List<String> result = new ArrayList<>();
        for (String line : lines)
        {
            if (line != null)
            {
                result.add(line);
            }
        }
        return String.join("\n", result); //$NON-NLS-1$
    }
}
