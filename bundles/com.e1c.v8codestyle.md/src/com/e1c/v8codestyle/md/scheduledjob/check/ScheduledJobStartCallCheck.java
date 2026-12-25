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
 *     malikov-pro - port of the APK check АПК_00180
 *******************************************************************************/
package com.e1c.v8codestyle.md.scheduledjob.check;

import static com._1c.g5.v8.dt.metadata.mdclass.MdClassPackage.Literals.SCHEDULED_JOB;
import static com._1c.g5.v8.dt.metadata.mdclass.MdClassPackage.Literals.SCHEDULED_JOB__METHOD_NAME;

import java.text.MessageFormat;
import java.util.List;

import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.emf.ecore.util.EcoreUtil;

import com._1c.g5.v8.bm.core.IBmObject;
import com._1c.g5.v8.dt.bsl.model.DynamicFeatureAccess;
import com._1c.g5.v8.dt.bsl.model.EmptyExpression;
import com._1c.g5.v8.dt.bsl.model.EmptyStatement;
import com._1c.g5.v8.dt.bsl.model.Expression;
import com._1c.g5.v8.dt.bsl.model.Invocation;
import com._1c.g5.v8.dt.bsl.model.Method;
import com._1c.g5.v8.dt.bsl.model.Module;
import com._1c.g5.v8.dt.bsl.model.SimpleStatement;
import com._1c.g5.v8.dt.bsl.model.Statement;
import com._1c.g5.v8.dt.bsl.model.StaticFeatureAccess;
import com._1c.g5.v8.dt.metadata.mdclass.CommonModule;
import com._1c.g5.v8.dt.metadata.mdclass.ScheduledJob;
import com.e1c.g5.v8.dt.check.CheckComplexity;
import com.e1c.g5.v8.dt.check.ICheckParameters;
import com.e1c.g5.v8.dt.check.components.BasicCheck;
import com.e1c.g5.v8.dt.check.settings.IssueSeverity;
import com.e1c.g5.v8.dt.check.settings.IssueType;
import com.e1c.v8codestyle.check.CommonSenseCheckExtension;
import com.e1c.v8codestyle.internal.md.CorePlugin;

/**
 * Checks that the handler of a scheduled job starts with a call of
 * {@code ОбщегоНазначения.ПриНачалеВыполненияРегламентногоЗадания()} with an argument.
 * Port of the APK check АПК_00180 (standard 540).
 */
public class ScheduledJobStartCallCheck
    extends BasicCheck
{

    /** Check id (apk-NNNNN prefix is the APK rule code). */
    public static final String CHECK_ID = "apk-00180-scheduled-job-start-call"; //$NON-NLS-1$

    private static final String COMMON_USE_MODULE = "ОбщегоНазначения"; //$NON-NLS-1$

    private static final String START_CALL = "ПриНачалеВыполненияРегламентногоЗадания"; //$NON-NLS-1$

    @Override
    public String getCheckId()
    {
        return CHECK_ID;
    }

    @Override
    protected void configureCheck(CheckConfigurer builder)
    {
        builder.title(Messages.ScheduledJobStartCallCheck_title)
            .description(Messages.ScheduledJobStartCallCheck_description)
            .complexity(CheckComplexity.NORMAL)
            .severity(IssueSeverity.MAJOR)
            .issueType(IssueType.ERROR)
            .extension(new CommonSenseCheckExtension(getCheckId(), CorePlugin.PLUGIN_ID))
            .topObject(SCHEDULED_JOB)
            .checkTop()
            .features(SCHEDULED_JOB__METHOD_NAME);
    }

    @Override
    protected void check(Object object, ResultAcceptor acceptor, ICheckParameters parameters, IProgressMonitor monitor)
    {
        if (monitor.isCanceled() || !(object instanceof ScheduledJob job))
        {
            return;
        }
        String[] parts = handlerParts(job.getMethodName());
        if (parts == null)
        {
            return;
        }
        Method method = findHandlerMethod(job, parts);
        if (method == null)
        {
            return;
        }
        Invocation firstCall = firstCall(method);
        if (firstCall == null || !isStartCall(firstCall))
        {
            acceptor.addIssue(MessageFormat.format(Messages.ScheduledJobStartCallCheck_missing_call, job.getName()),
                SCHEDULED_JOB__METHOD_NAME);
            return;
        }
        List<Expression> params = firstCall.getParams();
        boolean hasArgument = params.stream().anyMatch(param -> !(param instanceof EmptyExpression));
        if (!hasArgument)
        {
            acceptor.addIssue(MessageFormat.format(Messages.ScheduledJobStartCallCheck_missing_parameter, job.getName()),
                SCHEDULED_JOB__METHOD_NAME);
        }
    }

    private static Method findHandlerMethod(ScheduledJob job, String[] parts)
    {
        var transaction = ((IBmObject)job).bmGetTransaction();
        var modules = transaction.getTopObjectsByFqnIgnoreCase("CommonModule." + parts[1]); //$NON-NLS-1$
        CommonModule provider = null;
        while (modules.hasNext())
        {
            if (!(modules.next() instanceof CommonModule module) || provider != null)
            {
                return null;
            }
            provider = module;
        }
        if (provider == null || !provider.isServer())
        {
            return null;
        }
        Module source = provider.getModule();
        if (source != null && source.eIsProxy())
        {
            var resolved = transaction.getExternalObjectByUri(EcoreUtil.getURI(source));
            source = resolved instanceof Module module ? module : null;
        }
        if (source == null || source.eIsProxy())
        {
            return null;
        }
        Method target = null;
        for (Method method : source.allMethods())
        {
            if (parts[2].equalsIgnoreCase(method.getName()))
            {
                if (target != null)
                {
                    return null;
                }
                target = method;
            }
        }
        return target;
    }

    private static Invocation firstCall(Method method)
    {
        for (Statement statement : method.getStatements())
        {
            if (statement instanceof EmptyStatement)
            {
                continue;
            }
            if (statement instanceof SimpleStatement simple && simple.getLeft() instanceof Invocation invocation)
            {
                return invocation;
            }
            return null;
        }
        return null;
    }

    private static boolean isStartCall(Invocation call)
    {
        if (!(call.getMethodAccess() instanceof DynamicFeatureAccess access)
            || !START_CALL.equalsIgnoreCase(access.getName()))
        {
            return false;
        }
        return access.getSource() instanceof StaticFeatureAccess source
            && COMMON_USE_MODULE.equalsIgnoreCase(source.getName());
    }

    private static String[] handlerParts(String handler)
    {
        if (handler == null)
        {
            return null;
        }
        String normalized = handler.trim();
        String[] parts = normalized.split("\\."); //$NON-NLS-1$
        if (parts.length != 3)
        {
            return null;
        }
        if (!"CommonModule".equalsIgnoreCase(parts[0]) && !"ОбщийМодуль".equalsIgnoreCase(parts[0])) //$NON-NLS-1$ //$NON-NLS-2$
        {
            return null;
        }
        return parts;
    }
}
