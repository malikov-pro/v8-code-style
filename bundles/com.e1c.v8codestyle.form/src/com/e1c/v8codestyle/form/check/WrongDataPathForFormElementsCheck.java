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
 *     malikov-pro - port of the BSL Language Server diagnostic
 *     WrongDataPathForFormElementsDiagnostic
 *******************************************************************************/
package com.e1c.v8codestyle.form.check;

import static com._1c.g5.v8.dt.form.model.FormPackage.Literals.DATA_ITEM__DATA_PATH;
import static com._1c.g5.v8.dt.form.model.FormPackage.Literals.FORM;
import static com._1c.g5.v8.dt.form.model.FormPackage.Literals.FORM_FIELD;
import static com._1c.g5.v8.dt.form.model.FormPackage.Literals.TABLE;

import java.text.MessageFormat;

import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.xtext.EcoreUtil2;

import com._1c.g5.v8.dt.form.model.AbstractDataPath;
import com._1c.g5.v8.dt.form.model.DataItem;
import com._1c.g5.v8.dt.form.model.Form;
import com._1c.g5.v8.dt.form.model.FormField;
import com._1c.g5.v8.dt.form.model.IrresolvableDataPath;
import com._1c.g5.v8.dt.form.model.Table;
import com.e1c.g5.v8.dt.check.CheckComplexity;
import com.e1c.g5.v8.dt.check.ICheckParameters;
import com.e1c.g5.v8.dt.check.components.BasicCheck;
import com.e1c.g5.v8.dt.check.settings.IssueSeverity;
import com.e1c.g5.v8.dt.check.settings.IssueType;
import com.e1c.v8codestyle.check.CommonSenseCheckExtension;
import com.e1c.v8codestyle.internal.form.CorePlugin;

/**
 * Checks that form fields and tables have a data path. An unresolved data path is
 * reported by the built-in EDT {@code form-data-path} check and is not duplicated.
 * <p>
 * Narrow port of the BSL Language Server diagnostic WrongDataPathForFormElements
 * (the LS {@code ~} data path case). Command buttons are excluded: a command button
 * has no data path by design.
 *
 * @author malikov-pro
 */
public class WrongDataPathForFormElementsCheck
    extends BasicCheck
{

    public static final String CHECK_ID = "wrong-data-path-for-form-elements"; //$NON-NLS-1$

    @Override
    public String getCheckId()
    {
        return CHECK_ID;
    }

    @Override
    protected void configureCheck(CheckConfigurer builder)
    {
        builder.title(Messages.WrongDataPathForFormElementsCheck_title)
            .description(Messages.WrongDataPathForFormElementsCheck_description)
            .complexity(CheckComplexity.NORMAL)
            .severity(IssueSeverity.CRITICAL)
            .issueType(IssueType.ERROR)
            .extension(new CommonSenseCheckExtension(CHECK_ID, CorePlugin.PLUGIN_ID))
            .extension(new SkipBaseFormExtension())
            .topObject(FORM)
            .containment(FORM_FIELD)
            .features(DATA_ITEM__DATA_PATH)
            .containment(TABLE)
            .features(DATA_ITEM__DATA_PATH);
    }

    @Override
    protected void check(Object object, ResultAcceptor resultAceptor, ICheckParameters parameters,
        IProgressMonitor monitor)
    {
        if (monitor.isCanceled() || !(object instanceof FormField) && !(object instanceof Table))
        {
            return;
        }
        DataItem item = (DataItem)object;
        AbstractDataPath dataPath = item.getDataPath();
        if (dataPath != null
            && (dataPath instanceof IrresolvableDataPath || !dataPath.getSegments().isEmpty()))
        {
            // The path is set; unresolved paths belong to the built-in form-data-path check.
            return;
        }

        Form form = EcoreUtil2.getContainerOfType(item, Form.class);
        String formName = form != null && form.getMdForm() != null ? form.getMdForm().getName() : ""; //$NON-NLS-1$
        String message = MessageFormat.format(Messages.WrongDataPathForFormElementsCheck_message, item.getName(),
            formName);
        resultAceptor.addIssue(message, item, DATA_ITEM__DATA_PATH);
    }

}
