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
 *     malikov-pro - port of the APK check АПК_01215
 *******************************************************************************/
package com.e1c.v8codestyle.form.check;

import static com._1c.g5.v8.dt.dcs.model.schema.DcsPackage.Literals.DATA_COMPOSITION_SCHEMA;
import static com._1c.g5.v8.dt.dcs.model.schema.DcsPackage.Literals.DATA_COMPOSITION_SCHEMA__DATA_SETS;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.Set;

import org.eclipse.core.runtime.IProgressMonitor;

import com._1c.g5.v8.dt.dcs.model.schema.DataCompositionSchema;
import com._1c.g5.v8.dt.dcs.model.schema.DataCompositionSchemaDataSetQuery;
import com._1c.g5.v8.dt.dcs.model.schema.DataSet;
import com.e1c.g5.v8.dt.check.CheckComplexity;
import com.e1c.g5.v8.dt.check.ICheckParameters;
import com.e1c.g5.v8.dt.check.components.BasicCheck;
import com.e1c.g5.v8.dt.check.settings.IssueSeverity;
import com.e1c.g5.v8.dt.check.settings.IssueType;
import com.e1c.v8codestyle.check.CommonSenseCheckExtension;
import com.e1c.v8codestyle.internal.form.CorePlugin;

/**
 * Checks that aliases in query texts of data composition schema templates do not
 * match metadata object class names (Catalog, Document and others).
 * Port of the APK check АПК_01215 (standard 758).
 */
public class ApkDcsFieldAliasCheck
    extends BasicCheck
{

    /** Check id (apk-NNNNN prefix is the APK rule code). */
    public static final String CHECK_ID = "apk-01215-dcs-field-alias"; //$NON-NLS-1$

    private static final String KEYWORD_AS_RU = " КАК "; //$NON-NLS-1$

    private static final String KEYWORD_AS_EN = " AS "; //$NON-NLS-1$

    private static final char SPACE = ' ';

    private static final String LINE_COMMENT = "//"; //$NON-NLS-1$

    // Metadata object class names in the query language (RU/EN);
    // case-insensitive, 'ё' normalized to 'е'. Synced with apk-01214 and apk-01216.
    private static final Set<String> METADATA_CLASS_NAMES = Set.of(
        "СПРАВОЧНИК", "ДОКУМЕНТ", "ЖУРНАЛДОКУМЕНТОВ", "ПЕРЕЧИСЛЕНИЕ", "ОТЧЕТ", "ОБРАБОТКА", //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$ //$NON-NLS-6$
        "ПЛАНОБМЕНА", "ПЛАНСЧЕТОВ", "ПЛАНВИДОВХАРАКТЕРИСТИК", "ПЛАНВИДОВРАСЧЕТА", "КОНСТАНТА", //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$
        "ПОСЛЕДОВАТЕЛЬНОСТЬ", "РЕГИСТРСВЕДЕНИЙ", "РЕГИСТРНАКОПЛЕНИЯ", "РЕГИСТРБУХГАЛТЕРИИ", "РЕГИСТРРАСЧЕТА", //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$
        "БИЗНЕСПРОЦЕСС", "ЗАДАЧА", //$NON-NLS-1$ //$NON-NLS-2$
        "CATALOG", "DOCUMENT", "DOCUMENTJOURNAL", "ENUMERATION", "REPORT", "DATAPROCESSOR", //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$ //$NON-NLS-6$
        "EXCHANGEPLAN", "CHARTOFACCOUNTS", "CHARTOFCHARACTERISTICTYPES", "CHARTOFCALCULATIONTYPES", "CONSTANT", //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$
        "SEQUENCE", "INFORMATIONREGISTER", "ACCUMULATIONREGISTER", "ACCOUNTINGREGISTER", "CALCULATIONREGISTER", //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$
        "BUSINESSPROCESS", "TASK"); //$NON-NLS-1$ //$NON-NLS-2$

    @Override
    public String getCheckId()
    {
        return CHECK_ID;
    }

    @Override
    protected void configureCheck(CheckConfigurer builder)
    {
        builder.title(Messages.ApkDcsFieldAliasCheck_title)
            .description(Messages.ApkDcsFieldAliasCheck_description)
            .complexity(CheckComplexity.NORMAL)
            .severity(IssueSeverity.MINOR)
            .issueType(IssueType.CODE_STYLE)
            .extension(new CommonSenseCheckExtension(getCheckId(), CorePlugin.PLUGIN_ID))
            .topObject(DATA_COMPOSITION_SCHEMA)
            .features(DATA_COMPOSITION_SCHEMA__DATA_SETS);
    }

    @Override
    protected void check(Object object, ResultAcceptor resultAceptor, ICheckParameters parameters,
        IProgressMonitor monitor)
    {
        DataCompositionSchema schema = (DataCompositionSchema)object;
        for (DataSet dataSet : schema.getDataSets())
        {
            if (monitor.isCanceled())
            {
                return;
            }
            if (!(dataSet instanceof DataCompositionSchemaDataSetQuery queryDataSet))
            {
                continue;
            }
            String queryText = queryDataSet.getQuery();
            if (queryText == null || queryText.isBlank())
            {
                continue;
            }
            String normalizedText = normalize(queryText);
            searchKeyword(normalizedText, queryText, KEYWORD_AS_RU, queryDataSet, resultAceptor, monitor);
            searchKeyword(normalizedText, queryText, KEYWORD_AS_EN, queryDataSet, resultAceptor, monitor);
        }
    }

    private static String normalize(String queryText)
    {
        char[] characters = queryText.toCharArray();
        int lineStart = 0;
        for (int i = 0; i <= characters.length; i++)
        {
            if (i == characters.length || characters[i] == '\n')
            {
                blankLineComment(characters, lineStart, i);
                lineStart = i + 1;
            }
        }
        for (int i = 0; i < characters.length; i++)
        {
            switch (characters[i])
            {
                case '\t':
                case '\n':
                case '\r':
                case ',':
                case '(':
                case ')':
                case '{':
                case '}':
                case '"':
                    characters[i] = SPACE;
                    break;
                default:
                    break;
            }
        }
        return new String(characters);
    }

    private static void blankLineComment(char[] characters, int lineStart, int lineEnd)
    {
        int commentIndex = indexOf(characters, LINE_COMMENT, lineStart, lineEnd);
        if (commentIndex >= 0)
        {
            for (int i = commentIndex; i < lineEnd; i++)
            {
                characters[i] = SPACE;
            }
        }
    }

    private static int indexOf(char[] characters, String searched, int from, int to)
    {
        int limit = Math.min(to, characters.length) - searched.length();
        for (int i = Math.max(from, 0); i <= limit; i++)
        {
            boolean found = true;
            for (int j = 0; found && j < searched.length(); j++)
            {
                found = characters[i + j] == searched.charAt(j);
            }
            if (found)
            {
                return i;
            }
        }
        return -1;
    }

    private void searchKeyword(String normalizedText, String queryText, String keyword,
        DataCompositionSchemaDataSetQuery dataSet, ResultAcceptor resultAceptor, IProgressMonitor monitor)
    {
        int keywordIndex = normalizedText.indexOf(keyword);
        while (keywordIndex >= 0)
        {
            if (monitor.isCanceled())
            {
                return;
            }
            int aliasStart = keywordIndex + keyword.length();
            int aliasEnd = aliasStart;
            while (aliasEnd < normalizedText.length() && isAliasCharacter(normalizedText.charAt(aliasEnd)))
            {
                aliasEnd++;
            }
            if (aliasEnd > aliasStart)
            {
                String alias = normalizedText.substring(aliasStart, aliasEnd);
                String aliasUpper = alias.toUpperCase(Locale.ROOT).replace('Ё', 'Е');
                if (METADATA_CLASS_NAMES.contains(aliasUpper))
                {
                    int line = 1 + newLinesBefore(queryText, aliasStart);
                    String message = MessageFormat.format(
                        Messages.ApkDcsFieldAliasCheck_Alias_matches_metadata_class_name, alias,
                        dataSet.getName(), line);
                    resultAceptor.addIssue(message);
                }
            }
            keywordIndex = normalizedText.indexOf(keyword, keywordIndex + 1);
        }
    }

    private static boolean isAliasCharacter(char character)
    {
        return Character.isLetterOrDigit(character) || character == '_';
    }

    private static int newLinesBefore(String text, int position)
    {
        int count = 0;
        for (int i = 0; i < position && i < text.length(); i++)
        {
            if (text.charAt(i) == '\n')
            {
                count++;
            }
        }
        return count;
    }
}
