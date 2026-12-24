/*******************************************************************************
 * Copyright (C) 2022, 1C-Soft LLC and others.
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
package com.e1c.v8codestyle.bsl.qfix;

import org.eclipse.osgi.util.NLS;

/**
 * @author Artem Iliukhin
 *
 */
final class Messages
    extends NLS
{
    private static final String BUNDLE_NAME = Messages.class.getPackageName() + ".messages"; //$NON-NLS-1$
    public static String ApkFrenchQuotesFix_Description;
    public static String ApkFrenchQuotesFix_Details;

    public static String ApkYoLetterFix_Description;
    public static String ApkYoLetterFix_Details;

    public static String EmptyStatementFix_Description;
    public static String EmptyStatementFix_Details;

    public static String UselessTernaryFix_Description;
    public static String UselessTernaryFix_Details;

    public static String OneStatementPerLineFix_Description;
    public static String OneStatementPerLineFix_Details;

    public static String SpaceAtStartCommentFix_Description;
    public static String SpaceAtStartCommentFix_Details;

    public static String CommentedCodeFix_Description;
    public static String CommentedCodeFix_Details;

    public static String ConsecutiveEmptyLinesFix_Description;
    public static String ConsecutiveEmptyLinesFix_Details;
    public static String ExtraCommasFix_Description;
    public static String ExtraCommasFix_Details;
    public static String MissingSpaceFix_Description;
    public static String MissingSpaceFix_Details;

    public static String RemoveExportFix_Remove_export_keyword_des;
    public static String RemoveExportFix_Remove_export_keyword_det;

    static
    {
        // initialize resource bundle
        NLS.initializeMessages(BUNDLE_NAME, Messages.class);
    }

    private Messages()
    {
        // N/A
    }
}
