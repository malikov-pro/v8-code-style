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
 *     malikov-pro - quick fix for the APK check 00136
 *******************************************************************************/
package com.e1c.v8codestyle.form.fix;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.eclipse.emf.ecore.EStructuralFeature;

import com._1c.g5.v8.dt.form.model.FormGroup;
import com.e1c.g5.v8.dt.check.qfix.IFixSession;
import com.e1c.g5.v8.dt.check.qfix.components.BasicModelFixContext;
import com.e1c.g5.v8.dt.check.qfix.components.QuickFix;
import com.e1c.g5.v8.dt.check.qfix.components.SingleVariantModelBasicFix;

/**
 * Quick fix для проверки «Бессмысленная подсказка группы формы»: удаляет
 * подсказки, совпадающие с именем или заголовком группы после нормализации АПК.
 *
 * @author malikov-pro
 */
@QuickFix(checkId = "apk-00136-redundant-group-tooltip", supplierId = "com.e1c.v8codestyle.form")
public class RedundantGroupTooltipFix
    extends SingleVariantModelBasicFix<FormGroup>
{
    private static final String REMOVED_CHARACTERS = " ,.:;\"'!?%$#№@`~|&^\\/-_*()<>{}[]\t\n"; //$NON-NLS-1$

    @Override
    protected void configureFix(FixConfigurer configurer)
    {
        configurer.description(Messages.RedundantGroupTooltipFix_description);
    }

    @Override
    protected void applyChanges(FormGroup group, EStructuralFeature feature, BasicModelFixContext fixContext,
        IFixSession fixSession)
    {
        String name = normalize(group.getName());
        List<String> redundant = new ArrayList<>();
        for (Map.Entry<String, String> hint : group.getToolTip().entrySet())
        {
            if (hint.getValue() == null || hint.getValue().isBlank())
            {
                continue;
            }
            String normalized = normalize(hint.getValue());
            String title = normalize(group.getTitle().get(hint.getKey()));
            if (normalized.equals(name) || normalized.equals(title))
            {
                redundant.add(hint.getKey());
            }
        }
        for (String key : redundant)
        {
            group.getToolTip().removeKey(key);
        }
    }

    private static String normalize(String text)
    {
        if (text == null)
        {
            return ""; //$NON-NLS-1$
        }
        String upper = text.toUpperCase(Locale.ROOT);
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < upper.length(); i++)
        {
            char character = upper.charAt(i);
            if (REMOVED_CHARACTERS.indexOf(character) < 0)
            {
                result.append(character);
            }
        }
        return result.toString().replace("ГРУППА", ""); //$NON-NLS-1$ //$NON-NLS-2$
    }
}
