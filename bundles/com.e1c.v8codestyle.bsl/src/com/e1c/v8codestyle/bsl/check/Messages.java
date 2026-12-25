/*******************************************************************************
 * Copyright (C) 2021, 1C-Soft LLC and others.
 *
 * This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License 2.0
 * which is available at https://www.eclipse.org/legal/epl-2.0/
 *
 * SPDX-License-Identifier: EPL-2.0
 *
 * Contributors:
 *     1C-Soft LLC - initial API and implementation
 *     Aleksandr Kapralov - issue #17, #449, #458
 *******************************************************************************/
package com.e1c.v8codestyle.bsl.check;

import org.eclipse.osgi.util.NLS;

/**
 * NLS messages
 *
 * @author Dmitriy Marmyshev
 */
final class Messages
    extends NLS
{
    private static final String BUNDLE_NAME = Messages.class.getPackageName() + ".messages"; //$NON-NLS-1$
    public static String MultilingualStringHasAllDeclaredLanguagesCheck_title;
    public static String MultilingualStringHasAllDeclaredLanguagesCheck_description;
    public static String MultilingualStringUsingWithTemplateCheck_title;
    public static String MultilingualStringUsingWithTemplateCheck_description;
    public static String MultilingualStringCheck_languages;
    public static String MultilingualStringCheck_message;

    public static String SetPrivilegedModeCheck_title;
    public static String SetPrivilegedModeCheck_description;
    public static String SetPrivilegedModeCheck_message;

    public static String UseSystemInformationCheck_title;
    public static String InternetAccessCheck_title;
    public static String FileSystemAccessCheck_title;
    public static String ExternalAppStartingCheck_title;
    public static String ExcessiveAutoTestCheck_title;
    public static String UsageWriteLogEventCheck_title;
    public static String UsageWriteLogEventCheck_description;
    public static String UsageWriteLogEventCheck_arity;
    public static String UsageWriteLogEventCheck_level;
    public static String UsageWriteLogEventCheck_comment;
    public static String UsageWriteLogEventCheck_errorLevel;
    public static String UsageWriteLogEventCheck_details;
    public static String ExcessiveAutoTestCheck_description;
    public static String ExcessiveAutoTestCheck_message;
    public static String ExternalAppStartingCheck_description;
    public static String ExternalAppStartingCheck_message;
    public static String ExternalAppStartingCheck_pattern;
    public static String ExternalAppStartingCheck_navigation;
    public static String FileSystemAccessCheck_description;
    public static String FileSystemAccessCheck_message;
    public static String FileSystemAccessCheck_globalMethods;
    public static String FileSystemAccessCheck_newExpression;
    public static String InternetAccessCheck_description;
    public static String InternetAccessCheck_message;
    public static String UseSystemInformationCheck_description;
    public static String UseSystemInformationCheck_message;
    public static String TempFilesDirCheck_title;
    public static String TempFilesDirCheck_description;
    public static String TempFilesDirCheck_message;

    public static String AccessibilityAtClientInObjectModuleCheck_Declared_variable_accessible_AtClient;

    public static String AccessibilityAtClientInObjectModuleCheck_description;

    public static String AccessibilityAtClientInObjectModuleCheck_Event_handler_should_be_accessible_AtClient;

    public static String AccessibilityAtClientInObjectModuleCheck_Manager_event_handlers_allows_to_be_AtClient;

    public static String AccessibilityAtClientInObjectModuleCheck_Method_accessible_AtClient;

    public static String AccessibilityAtClientInObjectModuleCheck_Methods_should_be_AtClient;

    public static String AccessibilityAtClientInObjectModuleCheck_title;

    public static String ApkFrenchQuotesCheck_title;

    public static String ApkFrenchQuotesCheck_description;

    public static String ApkFrenchQuotesCheck_French_quotes_are_not_allowed_in_interface_text;

    public static String ApkMetadataViaObjectCheck_title;

    public static String ApkMetadataViaObjectCheck_description;

    public static String ApkMetadataViaObjectCheck_Use_object_Metadata_method;

    public static String ApkQueryEmptyResultCheck_title;

    public static String ApkQueryEmptyResultCheck_description;

    public static String ApkQueryEmptyResultCheck_Use_query_result_Empty_method;
    public static String ApkPostingsWriteOrderCheck_title;

    public static String ApkPostingsWriteOrderCheck_description;

    public static String ApkPostingsWriteOrderCheck_Explicit_postings_write;

    public static String DeletingCollectionItemCheck_title;

    public static String DeletingCollectionItemCheck_description;

    public static String DeletingCollectionItemCheck_Do_not_delete_collection_items_while_iterating;

    public static String SelfInsertionCheck_title;

    public static String SelfInsertionCheck_description;

    public static String SelfInsertionCheck_Remove_self_insertion;

    public static String IfElseDuplicatedConditionCheck_title;

    public static String IfElseDuplicatedConditionCheck_description;

    public static String IfElseDuplicatedConditionCheck_Duplicate_condition_of_If_statement;

    public static String MethodSizeCheck_title;

    public static String MethodSizeCheck_description;

    public static String MethodSizeCheck_Method_is_too_large;

    public static String MethodSizeCheck_Maximum_method_size;

    public static String LineLengthCheck_title;

    public static String LineLengthCheck_description;

    public static String LineLengthCheck_Line_is_too_long;

    public static String LineLengthCheck_Maximum_line_length;

    public static String FunctionShouldHaveReturnCheck_title;

    public static String FunctionShouldHaveReturnCheck_description;

    public static String FunctionShouldHaveReturnCheck_Function_has_no_Return_statement;

    public static String EmptyCodeBlockCheck_title;

    public static String EmptyCodeBlockCheck_description;

    public static String EmptyCodeBlockCheck_Empty_code_block;

    public static String EmptyCodeBlockCheck_If_condition;

    public static String EmptyCodeBlockCheck_ElsIf_condition;

    public static String EmptyCodeBlockCheck_Else_section;

    public static String EmptyCodeBlockCheck_Loop_body;

    public static String EmptyCodeBlockCheck_Treat_comments_as_code;

    public static String ApkYoLetterCheck_title;

    public static String ApkYoLetterCheck_description;

    public static String ApkYoLetterCheck_Yo_letter_is_not_allowed_in_module_text;

    public static String ApkZeroDocumentFieldsCheck_title;

    public static String ApkZeroDocumentFieldsCheck_description;

    public static String ApkZeroDocumentFieldsCheck_Zero_document_field;

    public static String ApkSumInQueryCheck_title;

    public static String ApkSumInQueryCheck_description;

    public static String ApkSumInQueryCheck_Sum_with_constant_operand_in_query;

    public static String ApkQueryFieldAliasCheck_title;

    public static String ApkQueryFieldAliasCheck_description;

    public static String ApkQueryFieldAliasCheck_Alias_matches_metadata_class_name;

    public static String CachedPublicCheck_Description;

    public static String CachedPublicCheck_Issue;

    public static String CachedPublicCheck_Title;

    public static String AttachableEventHandlerNameCheck_Description;

    public static String AttachableEventHandlerNameCheck_Event_handler_name_pattern;

    public static String AttachableEventHandlerNameCheck_Message;

    public static String AttachableEventHandlerNameCheck_Title;

    public static String CanonicalPragmaCheck_description;
    public static String CanonicalPragmaCheck_Pragma_0_is_not_written_canonically_correct_spelling_is_1;
    public static String CanonicalPragmaCheck_title;

    public static String ChangeAndValidateInsteadOfAroundCheck_description;
    public static String ChangeAndValidateInsteadOfAroundCheck_Use_ChangeAndValidate_instead_of_Around;
    public static String ChangeAndValidateInsteadOfAroundCheck_title;

    public static String CodeAfterAsyncCallCheck_Description;

    public static String CodeAfterAsyncCallCheck_Issue;

    public static String CodeAfterAsyncCallCheck_Parameter;

    public static String CodeAfterAsyncCallCheck_Title;

    public static String CommitTransactionCheck_Commit_transaction_must_be_in_try_catch;

    public static String CommitTransactionCheck_No_begin_transaction_for_commit_transaction;

    public static String RollbackTransactionCheck_No_begin_transaction_for_rollback_transaction;

    public static String RollbackTransactionCheck_No_commit_transaction_for_begin_transaction;

    public static String CommitTransactionCheck_No_rollback_transaction_for_begin_transaction;

    public static String CommitTransactionCheck_Should_be_no_executable_code_between_commit_and_exception;

    public static String RollbackTransactionCheck_Should_be_no_executable_code_between_exception_and_rollback;

    public static String BeginTransactionCheck_Executable_code_between_begin_transaction_and_try;

    public static String CommitTransactionCheck_Transaction_contains_empty_except;

    public static String CommitTransactionCheck_Transactions_is_broken;

    public static String CommitTransactionCheck_Transactions_is_broken_des;

    public static String BeginTransactionCheck_Begin_transaction_is_incorrect;

    public static String BeginTransactionCheck_Try_must_be_after_begin;

    public static String BeginTransactionCheck_Try_was_not_found_after_calling_begin;

    public static String CommonModuleMissingApiCheck_Description;

    public static String CommonModuleMissingApiCheck_Issue;

    public static String CommonModuleMissingApiCheck_Title;

    public static String CommonModuleNamedSelfReferenceCheck_description;

    public static String CommonModuleNamedSelfReferenceCheck_issue;

    public static String CommonModuleNamedSelfReferenceCheck_title;

    public static String CommonModuleServerCallCheck_Description;

    public static String CommonModuleServerCallCheck_Title;

    public static String CommonModuleServerCallCheck_Issue;

    public static String ConsecutiveEmptyLines_Description;

    public static String ConsecutiveEmptyLines_Parameter_title;

    public static String ConsecutiveEmptyLines_Sequence_of_empty_lines_between__0__and__1__is_greator_than__2;

    public static String ConsecutiveEmptyLines_Title;

    public static String DeprecatedProcedureOutsideDeprecatedRegionCheck_Deprecated_function_out_of_deprecated_area;

    public static String DeprecatedProcedureOutsideDeprecatedRegionCheck_description;

    public static String DeprecatedProcedureOutsideDeprecatedRegionCheck_title;

    public static String DontUseModalityModeCheck_Issue;

    public static String DontUseModalityModeCheck_Description;

    public static String DontUseModalityModeCheck_Title;

    public static String EmptyExceptStatementCheck_description;
    public static String EmptyExceptStatementCheck_title;

    public static String EventDataExchangeLoadCheck_Check_at_the_beginning_of_event_handler;
    public static String EventDataExchangeLoadCheck_description;
    public static String EventDataExchangeLoadCheck_Function_list_that_checks_DataExchange_Load;
    public static String EventDataExchangeLoadCheck_Mandatory_checking_of_DataExchangeLoad_is_absent_in_event_handler_0;
    public static String EventDataExchangeLoadCheck_No_return_in__DataExchange_Load__checking;
    public static String EventDataExchangeLoadCheck_title;

    public static String EventHandlerBooleanParamCheck_Check_only_in_event_handlers;

    public static String EventHandlerBooleanParamCheck_description;

    public static String EventHandlerBooleanParamCheck_Parameter_0_should_set_to_False;

    public static String EventHandlerBooleanParamCheck_Parameter_0_should_set_to_True;

    public static String EventHandlerBooleanParamCheck_Prams_to_set_to_False;

    public static String EventHandlerBooleanParamCheck_Prams_to_set_to_True;

    public static String EventHandlerBooleanParamCheck_title;

    public static String ExtensionMethodVisibleModeCheck_Description;

    public static String ExtensionMethodVisibleModeCheck_Issue;

    public static String ExtensionMethodVisibleModeCheck_Title;

    public static String ReadingAttributesFromDataBaseCheck_Message;

    public static String ReadingAttributesFromDataBaseCheck_Description;

    public static String ReadingAttributesFromDataBaseCheck_Issue__0;

    public static String ReadingAttributesFromDataBaseCheck_Title;

    public static String RedundantExportCheck_Escess_title;

    public static String RedundantExportCheck_Excess_description;

    public static String RedundantExportCheck_Exclude_title;

    public static String RedundantExportCheck_Unused_export_method__0;

    public static String RestrictionExecuteExternalCodeCheck_Description;

    public static String RestrictionExecuteExternalCodeCheck_Issue;

    public static String RestrictionExecuteExternalCodeCheck_Title;

    public static String RestrictionExecuteExternalCodeCheck_Parametr_Title;

    public static String ExportMethodInCommandFormModuleCheck_CheckClientMethodForm;

    public static String ExportMethodInCommandFormModuleCheck_CheckServerMethodForm;

    public static String ExportMethodInCommandFormModuleCheck_ExludeMethodNamePattern;

    public static String ExportMethodInCommandFormModuleCheck_Notify_description_methods;

    public static String ExportMethodInCommandModule_Do_not_emded_export_method_in_modules_of_command_des;

    public static String ExportMethodInCommandModule_Do_not_emded_export_method_in_modules_of_command_result;

    public static String ExportMethodInCommandModule_Do_not_use_export_method_in_commands_module;

    public static String ExportProcedureMissingCommentCheck_description;

    public static String ExportProcedureMissingCommentCheck_Export_procedure_missing_comment;

    public static String ExportProcedureMissingCommentCheck_title;

    public static String ExportVariableInObjectModuleCheck_Description;

    public static String ExportVariableInObjectModuleCheck_Issue;

    public static String ExportVariableInObjectModuleCheck_Title;

    public static String ExtensionVariablePrefixCheck_Description;

    public static String ExtensionVariablePrefixCheck_Title;

    public static String ExtensionVariablePrefixCheck_Variable_0_should_have_1_prefix;

    public static String ExtensionMethodPrefixCheck_Description;

    public static String ExtensionMethodPrefixCheck_Ext_method__0__should_have__1__prefix;

    public static String ExtensionMethodPrefixCheck_Title;

    public static String ManagerModuleNamedSelfReferenceCheck_description;

    public static String ManagerModuleNamedSelfReferenceCheck_issue;

    public static String ManagerModuleNamedSelfReferenceCheck_title;

    public static String ModuleStructureTopRegionCheck_Check_duplicates_of_standard_regions;

    public static String ModuleStructureTopRegionCheck_Check_order_of_standard_regions;

    public static String ModuleStructureTopRegionCheck_description;

    public static String ModuleStructureTopRegionCheck_error_message;

    public static String ModuleStructureTopRegionCheck_Exclude_region_name;

    public static String ModuleStructureTopRegionCheck_Region_has_duplicate;

    public static String ModuleStructureTopRegionCheck_Region_has_the_wrong_order;

    public static String ModuleStructureTopRegionCheck_Region_is_not_standard_for_current_type_of_module;

    public static String ModuleStructureTopRegionCheck_title;

    public static String ModuleUnusedMethodCheck_Title;
    public static String ModuleUnusedMethodCheck_Description;
    public static String ModuleUnusedMethodCheck_Exclude_method_name_pattern_title;
    public static String ModuleUnusedMethodCheck_Unused_method__0;

    public static String ModuleEmptyMethodCheck_Title;
    public static String ModuleEmptyMethodCheck_Description;
    public static String ModuleEmptyMethodCheck_Exclude_method_name_pattern_title;
    public static String ModuleEmptyMethodCheck_Allow_method_comments_title;
    public static String ModuleEmptyMethodCheck_Empty_method__0;

    public static String ModuleUnusedLocalVariableCheck_Title;
    public static String ModuleUnusedLocalVariableCheck_Description;
    public static String ModuleUnusedLocalVariableCheck_Unused_local_variable__0;
    public static String ModuleUnusedLocalVariableCheck_Probably_variable_not_initilized_yet__0;

    public static String ModuleStructureEventFormRegionsCheck_Description;

    public static String ModuleStructureEventFormRegionsCheck_Event_method__0__can_not_be_placed_in_the_region__1;

    public static String ModuleStructureEventFormRegionsCheck_Event_method__0__should_be_placed_in_the_region__1;

    public static String ModuleStructureEventFormRegionsCheck_Excluded_method_names;

    public static String ModuleStructureEventFormRegionsCheck_Multilevel_nesting_of_regions;

    public static String ModuleStructureEventFormRegionsCheck_Title;

    public static String ModuleStructureEventRegionsCheck_Description;

    public static String ModuleStructureEventRegionsCheck_Event_handler__0__not_region__1;

    public static String ModuleStructureEventRegionsCheck_Only_event_methods__0;

    public static String ModuleStructureEventRegionsCheck_Title;

    public static String ModuleStructureInitCodeInRegion_Description;

    public static String ModuleStructureInitCodeInRegion_Issue__0;

    public static String ModuleStructureInitCodeInRegion_Title;

    public static String ModuleStructureMethodInRegionCheck_Description;

    public static String ModuleStructureMethodInRegionCheck_Method_should_be_placed_in_one_of_the_standard_regions;

    public static String ModuleStructureMethodInRegionCheck_Multilevel_nesting_of_regions;

    public static String ModuleStructureMethodInRegionCheck_Only_export;

    public static String ModuleStructureMethodInRegionCheck_Title;

    public static String ModuleStructureVariablesInRegionCheck_Description;

    public static String ModuleStructureVariablesInRegionCheck_Issue__0;

    public static String ModuleStructureVariablesInRegionCheck_Title;

    public static String PasswordStorageSecureCheck_Title;

    public static String PasswordStorageSecureCheck_Description;

    public static String PasswordStorageSecureCheck_Issue;

    public static String PasswordStorageSecureCheck_Parameter_Title;

    public static String QueryInLoop_check_query_in_infinite_loop;
    public static String QueryInLoop_description;
    public static String QueryInLoop_Loop_has_method_with_query__0;
    public static String QueryInLoop_Loop_has_query;
    public static String QueryInLoop_title;

    public static String CreateQueryInCycle_title;

    public static String CreateQueryInCycle_description;

    public static String CreateQueryInCycle_execute_query_in_loop;

    public static String SelfAssignCheck_Title;

    public static String SelfAssignCheck_Description;

    public static String SelfAssignCheck_Self_assign_issue;

    public static String SemicolonMissingCheck_Description;

    public static String SemicolonMissingCheck_Title;

    public static String SemicolonMissingCheck_Issue;

    public static String SelfReferenceCheck_check_object_module;

    public static String SelfReferenceCheck_check_only_existing_form_properties;

    public static String SelfReferenceCheck_Description;

    public static String SelfReferenceCheck_Title;

    public static String SelfReferenceCheck_Issue;

    public static String ServerExecutionSafeModeCheck_description;

    public static String ServerExecutionSafeModeCheck_eval_issue;

    public static String ServerExecutionSafeModeCheck_execute_issue;

    public static String ServerExecutionSafeModeCheck_title;

    public static String SecuritySoftwareCall_Description;

    public static String SecuritySoftwareCall_Title;

    public static String SecuritySoftwareCall_Issue;

    public static String StructureCtorTooManyKeysCheck_description;
    public static String StructureCtorTooManyKeysCheck_Maximum_structure_constructor_keys;
    public static String StructureCtorTooManyKeysCheck_Structure_constructor_has_more_than__0__keys;
    public static String StructureCtorTooManyKeysCheck_title;

	public static String NotSupportGotoOperatorWebCheck_Title;
    public static String NotSupportGotoOperatorWebCheck_Description;
    public static String NotSupportGotoOperatorWebCheck_Issue;

    public static String NewColorCheck_Use_style_elements;

    public static String NewColorCheck_Use_style_elements_not_specific_values;

    public static String NewColorCheck_Using_new_color;

    public static String NewFontCheck_Description;

    public static String NewFontCheck_Issue;

    public static String NewFontCheck_Title;

    public static String NstrStringLiteralFormatCheck_Check_empty_interface_for_each_language;

    public static String NstrStringLiteralFormatCheck_description;

    public static String NstrStringLiteralFormatCheck_NStr_contains_unknown_language_code__S;

    public static String NstrStringLiteralFormatCheck_NStr_format_is_incorrect__E;

    public static String NstrStringLiteralFormatCheck_NStr_message_for_code__S__ends_with_space;

    public static String NstrStringLiteralFormatCheck_NStr_message_for_language_code__S__is_empty;

    public static String NstrStringLiteralFormatCheck_NStr_message_is_empty;

    public static String NstrStringLiteralFormatCheck_NStr_method_should_accept_string_as_first_param;

    public static String NstrStringLiteralFormatCheck_title;

    public static String RegionEmptyCheck_description;

    public static String RegionEmptyCheck_Region_is_empty;

    public static String RegionEmptyCheck_title;

    public static String RollbackTransactionCheck_Rollback_transaction_must_be_in_try_catch;

    public static String RollbackTransactionCheck_Transactions_is_broken;

    public static String RollbackTransactionCheck_Transactions_is_broken_des;

    public static String UseGotoOperatorCheck_description;

    public static String UseGotoOperatorCheck_title;
    public static String TryNumberCheck_title;
    public static String MissedRequiredParameterCheck_title;
    public static String BadExceptionCategoryCheck_title;
    public static String UnsafeFindByCodeCheck_title;
    public static String CurrentRowAccessCheck_title;
    public static String EventHandlerInvalidSignatureCheck_title;
    public static String EventHandlerInvalidSignatureCheck_description;
    public static String EventHandlerInvalidSignatureCheck_message;
    public static String CurrentRowAccessCheck_description;
    public static String CurrentRowAccessCheck_message;
    public static String UnsafeFindByCodeCheck_description;
    public static String UnsafeFindByCodeCheck_message;
    public static String BadExceptionCategoryCheck_description;
    public static String BadExceptionCategoryCheck_message;
    public static String MissedRequiredParameterCheck_description;
    public static String MissedRequiredParameterCheck_message;
    public static String TryNumberCheck_description;
    public static String TryNumberCheck_message;
    public static String UnsafeSafeModeMethodCallCheck_title;
    public static String UnsafeSafeModeMethodCallCheck_description;
    public static String UnsafeSafeModeMethodCallCheck_message;
    public static String UsingFindElementByStringCheck_title;
    public static String UsingFindElementByStringCheck_description;
    public static String UsingFindElementByStringCheck_message;

    public static String UseGotoOperatorCheck_Use_Goto_operator;

    public static String UseGotoOperatorCheck_Use_Label_with_Goto_operator;

    public static String UnknownFormParameterAccessCheck_description;

    public static String UnknownFormParameterAccessCheck_title;

    public static String UnknownFormParameterAccessCheck_Unknown_form_parameter_access;

    public static String UseNonRecommendedMethods_description;

    public static String UseNonRecommendedMethods_message;

    public static String UseNonRecommendedMethods_parameter;

    public static String UseNonRecommendedMethods_title;

    public static String MethodOptionalParameterBeforeRequiredCheck_description;

    public static String MethodOptionalParameterBeforeRequiredCheck_Optional_parameter_before_required;

    public static String MethodOptionalParameterBeforeRequiredCheck_title;

    public static String MethodTooManyPramsCheck_description;

    public static String MethodTooManyPramsCheck_Max_parameters;

    public static String MethodTooManyPramsCheck_Max_parameters_with_default_value;

    public static String MethodTooManyPramsCheck_Method_has_more_than__N__params;

    public static String MethodTooManyPramsCheck_Method_has_more_than__N__params_with_default_value;

    public static String MethodTooManyPramsCheck_title;

    public static String MethodSemicolonExtraCheck_Description;

    public static String MethodSemicolonExtraCheck_Title;

    public static String MethodSemicolonExtraCheck_Issue;

    public static String MissingTemporaryFileDeletionCheck_Delete_File_Methods;

    public static String MissingTemporaryFileDeletionCheck_description;

    public static String MissingTemporaryFileDeletionCheck_Missing_Temporary_File_Deletion;

    public static String MissingTemporaryFileDeletionCheck_title;

    public static String FormDataToValueCheck_Description;

    public static String FormDataToValueCheck_Issue;

    public static String FormDataToValueCheck_Title;

    public static String FormModulePragmaCheck_description;

    public static String FormModulePragmaCheck_Form_module_compilation_pragma_used;

    public static String FormModulePragmaCheck_title;

    public static String NotifyDescriptionToServerProcedureCheck_description;

    public static String NotifyDescriptionToServerProcedureCheck_Notify_description_procedure_should_be_export;

    public static String NotifyDescriptionToServerProcedureCheck_Notify_description_to_Server_procedure;

    public static String NotifyDescriptionToServerProcedureCheck_title;

    public static String FormModuleMissingPragmaCheck_description;

    public static String FormModuleMissingPragmaCheck_Missing_compilation_directives;

    public static String FormModuleMissingPragmaCheck_title;

    public static String FormSelfReferenceOutdatedCheck_Description;

    public static String FormSelfReferenceOutdatedCheck_Issue;

    public static String FormSelfReferenceOutdatedCheck_Title;

    public static String InvocationFormEventHandlerCheck_Program_invocation_of_form_event_handler_description;

    public static String InvocationFormEventHandlerCheck_Program_invocation_of_form_event_handler_result;

    public static String InvocationFormEventHandlerCheck_Program_invocation_of_form_event_handler_title;

    public static String IsInRoleCheck_Exception_Roles;

    public static String IsInRoleCheck_Use_AccessRight;

    public static String IsInRoleCheck_Use_AccessRight_instead_IsInRole;

    public static String IsInRoleCheck_Using_IsInRole;

    public static String IsInRoleMethodRoleExistCheck_description;

    public static String IsInRoleMethodRoleExistCheck_Role_named_not_exists_in_configuration;

    public static String IsInRoleMethodRoleExistCheck_title;

    public static String ModuleUndefinedVariableCheck_Title;
    public static String ModuleUndefinedVariableCheck_Description;
    public static String ModuleUndefinedVariable_msg;
    public static String ModuleUndefinedMethodCheck_Title;
    public static String ModuleUndefinedMethodCheck_Description;
    public static String ModuleUndefinedFunctionCheck_Title;
    public static String ModuleUndefinedFunctionCheck_Description;
    public static String ModuleUndefinedFunction_msg;
    public static String ModuleUndefinedMethod_msg;

    public static String LockOutOfTry_Checks_for_init_of_the_data_lock;

    public static String LockOutOfTry_Lock_out_of_try;

    public static String LockOutOfTry_Method_lock_out_of_try;

    public static String OptionalFormParameterAccessCheck_description;

    public static String OptionalFormParameterAccessCheck_Optional_form_parameter_access;

    public static String OptionalFormParameterAccessCheck_title;

    public static String VariableNameInvalidCheck_description;
    public static String VariableNameInvalidCheck_message_variable_length_is_less_than;
    public static String VariableNameInvalidCheck_param_MIN_NAME_LENGTH_PARAM_title;
    public static String VariableNameInvalidCheck_title;
    public static String VariableNameInvalidCheck_variable_name_is_invalid;
    public static String VariableNameInvalidCheck_variable_name_must_start_with_a_capital_letter;
    public static String VariableNameInvalidCheck_variable_name_starts_with_an_underline;

    public static String EmptyStatementCheck_title;
    public static String EmptyStatementCheck_description;
    public static String EmptyStatementCheck_Remove_empty_statement;

    public static String UselessTernaryOperatorCheck_title;
    public static String UselessTernaryOperatorCheck_description;
    public static String UselessTernaryOperatorCheck_Useless_ternary_operator;

    public static String TernaryOperatorUsageCheck_title;
    public static String TernaryOperatorUsageCheck_description;
    public static String TernaryOperatorUsageCheck_Use_if_instead_of_ternary_operator;

    public static String NestedTernaryOperatorCheck_title;
    public static String NestedTernaryOperatorCheck_description;
    public static String NestedTernaryOperatorCheck_Nested_ternary_operator;

    public static String IfElseDuplicatedCodeBlockCheck_title;
    public static String IfElseDuplicatedCodeBlockCheck_description;
    public static String IfElseDuplicatedCodeBlockCheck_Duplicated_code_block;

    public static String IdenticalExpressionsCheck_title;
    public static String IdenticalExpressionsCheck_description;
    public static String IdenticalExpressionsCheck_Identical_expressions;
    public static String IdenticalExpressionsCheck_Popular_divisors;

    public static String RewriteMethodParameterCheck_title;
    public static String RewriteMethodParameterCheck_description;
    public static String RewriteMethodParameterCheck_Parameter_rewrite_without_use;

    public static String OneStatementPerLineCheck_title;
    public static String OneStatementPerLineCheck_description;
    public static String OneStatementPerLineCheck_Move_to_new_line;

    public static String UsingHardcodePathCheck_title;
    public static String UsingHardcodePathCheck_description;
    public static String UsingHardcodePathCheck_Hardcode_path;
    public static String UsingHardcodePathCheck_Std_paths_unix;

    public static String UsingHardcodeNetworkAddressCheck_title;
    public static String UsingHardcodeNetworkAddressCheck_description;
    public static String UsingHardcodeNetworkAddressCheck_Hardcode_ip_address;
    public static String UsingHardcodeNetworkAddressCheck_Exclusion_words;
    public static String UsingHardcodeNetworkAddressCheck_Popular_version_exclusion;

    public static String UsingHardcodeSecretInformationCheck_title;
    public static String UsingHardcodeSecretInformationCheck_description;
    public static String UsingHardcodeSecretInformationCheck_Hardcode_secret;
    public static String UsingHardcodeSecretInformationCheck_Hardcode_secret_in_connection;
    public static String UsingHardcodeSecretInformationCheck_Search_words;

    public static String DeprecatedFindCheck_title;
    public static String DeprecatedMethodCallCheck_title;
    public static String DeprecatedAttributes8312Check_title;
    public static String UnavailableMemberCallCheck_title;
    public static String UnavailableMemberCallCheck_description;
    public static String UnavailableMemberCallCheck_message;
    public static String AllFunctionPathMustHaveReturnCheck_title;
    public static String AllFunctionPathMustHaveReturnCheck_description;
    public static String AllFunctionPathMustHaveReturnCheck_message;
    public static String AllFunctionPathMustHaveReturnCheck_Loops_executed_at_least_once;
    public static String AllFunctionPathMustHaveReturnCheck_Ignore_missing_else_on_exit;
    public static String UnreachableCodeCheck_title;
    public static String UnreachableCodeCheck_message;
    public static String UnreachableCodeCheck_description;
    public static String DeprecatedAttributes8312Check_description;
    public static String DeprecatedAttributes8312Check_message;
    public static String DeprecatedMethodCallCheck_description;
    public static String DeprecatedMethodCallCheck_message;
    public static String DeprecatedFindCheck_description;
    public static String DeprecatedFindCheck_Use_StrFind_instead_of_Find;

    public static String DeprecatedCurrentDateCheck_title;
    public static String DeprecatedCurrentDateCheck_description;
    public static String DeprecatedCurrentDateCheck_Use_CurrentSessionDate_instead_of_CurrentDate;

    public static String SpaceAtStartCommentCheck_title;
    public static String SpaceAtStartCommentCheck_description;
    public static String SpaceAtStartCommentCheck_Space_at_comment_start;
    public static String SpaceAtStartCommentCheck_Comments_annotation;

    public static String CommentedCodeCheck_title;
    public static String CommentedCodeCheck_description;
    public static String CommentedCodeCheck_Commented_out_code;
    public static String CommentedCodeCheck_Threshold;
    public static String CommentedCodeCheck_Exclusion_prefixes;

    public static String OSUsersMethodCheck_title;
    public static String OSUsersMethodCheck_description;
    public static String OSUsersMethodCheck_Check_potentially_malicious_use_of_OS_users_method;

    public static String TimeoutsInExternalResourcesCheck_title;
    public static String TimeoutsInExternalResourcesCheck_description;
    public static String TimeoutsInExternalResourcesCheck_Timeout_not_specified;
    public static String TimeoutsInExternalResourcesCheck_Analyze_mail;

    public static String MissingSpaceCheck_title;
    public static String MissingSpaceCheck_description;
    public static String MissingSpaceCheck_Missing_space;
    public static String MissingSpaceCheck_Left;
    public static String MissingSpaceCheck_Right;

    public static String MagicNumberCheck_title;
    public static String MagicNumberCheck_description;
    public static String MagicNumberCheck_Magic_number;
    public static String MagicNumberCheck_Authorized_numbers;
    public static String MagicNumberCheck_Allow_magic_indexes;

    public static String MagicDateCheck_title;
    public static String MagicDateCheck_description;
    public static String MagicDateCheck_Magic_date;
    public static String MagicDateCheck_Authorized_dates;

    public static String IfConditionComplexityCheck_title;
    public static String IfConditionComplexityCheck_description;
    public static String IfConditionComplexityCheck_Too_many_conditions;
    public static String IfConditionComplexityCheck_Max_condition_complexity;

    public static String NestedStatementsCheck_title;
    public static String NestedStatementsCheck_description;
    public static String NestedStatementsCheck_Too_many_nested_statements;
    public static String NestedStatementsCheck_Max_allowed_level;

    public static String CyclomaticComplexityCheck_title;
    public static String CyclomaticComplexityCheck_description;
    public static String CyclomaticComplexityCheck_Cyclomatic_complexity;
    public static String CyclomaticComplexityCheck_Complexity_threshold;

    public static String CognitiveComplexityCheck_title;
    public static String CognitiveComplexityCheck_Check_module_body;
    public static String CyclomaticComplexityCheck_Check_module_body;
    public static String CognitiveComplexityCheck_description;
    public static String CognitiveComplexityCheck_Cognitive_complexity;
    public static String CognitiveComplexityCheck_Complexity_threshold;

    public static String UsingModalWindowsCheck_title;
    public static String UsingModalWindowsCheck_description;
    public static String UsingModalWindowsCheck_Do_not_use_modal_windows;

    public static String UsingSynchronousCallsCheck_title;
    public static String UsingSynchronousCallsCheck_description;
    public static String UsingSynchronousCallsCheck_message;

    public static String MissingTempStorageDeletionCheck_title;
    public static String MissingTempStorageDeletionCheck_description;
    public static String MissingTempStorageDeletionCheck_Missing_temp_storage_deletion;

    public static String UnusedParametersCheck_title;
    public static String UnusedParametersCheck_description;
    public static String UnusedParametersCheck_Unused_parameter;

    public static String ApkReuseModuleReturnCheck_title;
    public static String ApkReuseModuleReturnCheck_description;
    public static String ApkReuseModuleReturnCheck_Export_procedure_is_meaningless;
    public static String ApkReuseModuleReturnCheck_Function_returns_constant;

    public static String ApkSessionParamInitCheck_title;
    public static String ApkSessionParamInitCheck_description;
    public static String ApkSessionParamInitCheck_Session_parameter_assignment;
    public static String ObsoleteObjectModuleCheck_title;
    public static String ObsoleteObjectModuleCheck_description;
    public static String ObsoleteObjectModuleCheck_Module_has_code;

    public static String OverridableModuleNonExportMethodCheck_title;
    public static String OverridableModuleNonExportMethodCheck_description;
    public static String OverridableModuleNonExportMethodCheck_Method_is_not_export;

    public static String OverridableModuleNonDeprecatedFunctionCheck_title;
    public static String OverridableModuleNonDeprecatedFunctionCheck_description;
    public static String OverridableModuleNonDeprecatedFunctionCheck_Function_is_not_deprecated;

    public static String OverridableModuleTopRegionCheck_title;
    public static String OverridableModuleTopRegionCheck_description;
    public static String OverridableModuleTopRegionCheck_Region_is_not_allowed;

    public static String OverridableModuleRedundantCodeCheck_title;
    public static String OverridableModuleRedundantCodeCheck_description;
    public static String OverridableModuleRedundantCodeCheck_Redundant_code;

    public static String OverridableModuleProcedureNameCheck_title;
    public static String OverridableModuleProcedureNameCheck_description;
    public static String OverridableModuleProcedureNameCheck_Method_name_does_not_match;

    public static String OverridableModuleParametersCheck_title;
    public static String OverridableModuleParametersCheck_description;
    public static String OverridableModuleParametersCheck_Parameters_count_does_not_match;
    public static String OverridableModuleParametersCheck_Parameters_order_does_not_match;

    public static String OverridableModuleSeeCommentCheck_title;
    public static String OverridableModuleSeeCommentCheck_description;
    public static String OverridableModuleSeeCommentCheck_Missing_see_comment;

    public static String TypeByMetadataNameCheck_title;
    public static String TypeByMetadataNameCheck_description;
    public static String TypeByMetadataNameCheck_Type_determined_by_metadata_name;
    public static String ApkCutCommentsFormatCheck_title;
    public static String ApkCutCommentsFormatCheck_description;
    public static String ApkCutCommentsFormatCheck_Wrong_comment_format;
    public static String ApkCutCommentsFormatCheck_Comment_not_allowed;
    public static String ApkCutCommentsFormatCheck_Localization_module_missing_comment;
    public static String ApkCutCommentsFormatCheck_Missing_pair;

    public static String ApkStringConcatInLoopCheck_title;
    public static String ApkStringConcatInLoopCheck_description;
    public static String ApkStringConcatInLoopCheck_String_concatenation_in_loop;
    public static String ApkLogEventLocalizationCheck_title;
    public static String ApkLogEventLocalizationCheck_description;
    public static String ApkLogEventLocalizationCheck_event_not_localized;
    public static String ApkLogEventLocalizationCheck_comment_not_localized;
    public static String ApkLogEventLocalizationCheck_space_after_dot;
    public static String ApkInterfaceTextLocalizationCheck_title;
    public static String ApkInterfaceTextLocalizationCheck_description;
    public static String ApkInterfaceTextLocalizationCheck_in_condition;
    public static String ApkInterfaceTextLocalizationCheck_not_localizable;
    public static String ApkScheduledJobsManagerCheck_title;
    public static String ApkScheduledJobsManagerCheck_description;
    public static String ApkScheduledJobsManagerCheck_Direct_manager_access;

    public static String ApkFileGlobalMethodsCheck_title;
    public static String ApkFileGlobalMethodsCheck_description;
    public static String ApkFileGlobalMethodsCheck_Global_file_method;
    public static String ApkFileGlobalMethodsCheck_File_dialog_show;

    public static String ApkRegistrarAccessCheck_title;
    public static String ApkRegistrarAccessCheck_description;
    public static String ApkRegistrarAccessCheck_Registrar_access_breaks_self_sufficiency;
    public static String ApkNoYouPronounCheck_title;
    public static String ApkNoYouPronounCheck_description;
    public static String ApkNoYouPronounCheck_Message_addresses_user_with_pronoun;

    public static String ApkNoExclamationMarkCheck_title;
    public static String ApkNoExclamationMarkCheck_description;
    public static String ApkNoExclamationMarkCheck_Message_contains_exclamation_mark;

    public static String ApkLinuxUnsupportedCheck_title;
    public static String ApkLinuxUnsupportedCheck_description;
    public static String ApkLinuxUnsupportedCheck_Unsupported_construct;

    public static String ApkPathSeparatorMaskCheck_title;
    public static String ApkPathSeparatorMaskCheck_description;
    public static String ApkPathSeparatorMaskCheck_Manual_path_separator;
    public static String ApkPathSeparatorMaskCheck_Manual_all_files_mask;
    public static String ApkMainLanguageCodeCheck_title;
    public static String ApkMainLanguageCodeCheck_description;
    public static String ApkMainLanguageCodeCheck_Use_MainLanguageCode_function;

    public static String ApkUpdateHandlerVersionFormatCheck_title;
    public static String ApkUpdateHandlerVersionFormatCheck_description;
    public static String ApkUpdateHandlerVersionFormatCheck_Invalid_version_format;
    public static String ApkConstantWriteInTransactionCheck_title;
    public static String ApkConstantWriteInTransactionCheck_description;
    public static String ApkConstantWriteInTransactionCheck_Constant_write_in_transaction;

    public static String LockWithoutLockCall_title;
    public static String LockWithoutLockCall_description;
    public static String LockWithoutLockCall_Lock_method_is_not_called;
    public static String FormModuleParametersParameterCheck_title;
    public static String FormModuleParametersParameterCheck_description;
    public static String FormModuleParametersParameterCheck_Parameter_named_Parameters;

    public static String ObjectModuleParameterMatchesAttributeCheck_title;
    public static String ObjectModuleParameterMatchesAttributeCheck_description;
    public static String ObjectModuleParameterMatchesAttributeCheck_Parameter_matches_attribute;
    public static String NstrSyntaxCheck_title;
    public static String NstrSyntaxCheck_description;
    public static String NstrSyntaxCheck_String_does_not_match_pattern;
    public static String UnreachableCodeLiteCheck_title;

    public static String UnreachableCodeLiteCheck_description;

    public static String UnreachableCodeLiteCheck_Unreachable_code;
    public static String NstrUnprintableCharsCheck_title;
    public static String NstrUnprintableCharsCheck_description;
    public static String NstrUnprintableCharsCheck_Unprintable_character_at_edge;
    public static String NotifyChangedHandlerExistCheck_title;
    public static String NotifyChangedHandlerExistCheck_description;
    public static String NotifyChangedHandlerExistCheck_Handler_does_not_exist;

    public static String DeprecatedMethodReferencesObsoleteCheck_title;
    public static String DeprecatedMethodReferencesObsoleteCheck_description;
    public static String DeprecatedMethodReferencesObsoleteCheck_Deprecated_references_deprecated;

    public static String DeprecatedMethodReferencesMissingCheck_title;
    public static String DeprecatedMethodReferencesMissingCheck_description;
    public static String DeprecatedMethodReferencesMissingCheck_Deprecated_references_missing;
    public static String DfioNonExistentSubsystemCheck_title;

    public static String DfioNonExistentSubsystemCheck_description;

    public static String DfioNonExistentSubsystemCheck_Subsystem_does_not_exist;

    public static String DfioNoConsumerCheck_title;

    public static String DfioNoConsumerCheck_description;

    public static String DfioNoConsumerCheck_No_consumer_comment;

    public static String DfioNotInPublicRegionCheck_title;

    public static String DfioNotInPublicRegionCheck_description;

    public static String DfioNotInPublicRegionCheck_Region_is_not_inside_public;
    public static String BadWordsCheck_title;
    public static String BadWordsCheck_Find_in_comments;
    public static String EmptyCodeBlockCheck_Try_block;

    public static String BadWordsCheck_description;

    public static String BadWordsCheck_Prohibited_word_found;

    public static String BadWordsCheck_Words;

    public static String DoubleNegativesCheck_title;
    public static String UnaryPlusInConcatenationCheck_title;
    public static String IncorrectUseOfStrTemplateCheck_title;
    public static String DisableSafeModeCheck_title;
    public static String DisableSafeModeCheck_description;
    public static String DisableSafeModeCheck_message;
    public static String FunctionOutParameterCheck_title;
    public static String FunctionOutParameterCheck_description;
    public static String FunctionOutParameterCheck_message;
    public static String UseLessForEachCheck_title;
    public static String IfElseIfEndsWithElseCheck_title;
    public static String IfElseIfEndsWithElseCheck_description;
    public static String IfElseIfEndsWithElseCheck_message;
    public static String ReservedParameterNamesCheck_title;
    public static String ReservedParameterNamesCheck_description;
    public static String ReservedParameterNamesCheck_message;
    public static String ReservedParameterNamesCheck_parameter;
    public static String NestedConstructorsInStructureDeclarationCheck_title;
    public static String UsingServiceTagCheck_title;
    public static String UsingServiceTagCheck_description;
    public static String UsingServiceTagCheck_message;
    public static String UsingServiceTagCheck_parameter;
    public static String TooManyReturnsCheck_title;
    public static String TooManyReturnsCheck_description;
    public static String TooManyReturnsCheck_message;
    public static String TooManyReturnsCheck_parameter;
    public static String DuplicateStringLiteralCheck_title;
    public static String CompareWithBooleanCheck_title;
    public static String CompareWithBooleanCheck_description;
    public static String CompareWithBooleanCheck_message;
    public static String FunctionReturnsSamePrimitiveCheck_title;
    public static String FunctionReturnsSamePrimitiveCheck_description;
    public static String FunctionReturnsSamePrimitiveCheck_message;
    public static String FunctionReturnsSamePrimitiveCheck_attachable;
    public static String FunctionReturnsSamePrimitiveCheck_case;
    public static String DuplicateStringLiteralCheck_description;
    public static String DuplicateStringLiteralCheck_message;
    public static String DuplicateStringLiteralCheck_copies;
    public static String DuplicateStringLiteralCheck_file;
    public static String DuplicateStringLiteralCheck_case;
    public static String DuplicateStringLiteralCheck_length;
    public static String NestedConstructorsInStructureDeclarationCheck_description;
    public static String NestedConstructorsInStructureDeclarationCheck_message;
    public static String UseLessForEachCheck_description;
    public static String UseLessForEachCheck_message;
    public static String IncorrectUseOfStrTemplateCheck_description;
    public static String IncorrectUseOfStrTemplateCheck_message;
    public static String UnaryPlusInConcatenationCheck_description;
    public static String UnaryPlusInConcatenationCheck_message;
    public static String DoubleNegativesCheck_description;
    public static String DoubleNegativesCheck_message;
    public static String DuplicateRegionCheck_title;
    public static String DuplicateRegionCheck_description;
    public static String DuplicateRegionCheck_message;
    public static String CommonModuleVariableConflictCheck_issue;
    public static String CommonModuleVariableConflictCheck_title;
    public static String CommonModuleVariableConflictCheck_description;
    public static String ExtraCommasCheck_title;
    public static String ExtraCommasCheck_description;
    public static String ExtraCommasCheck_message;
    public static String LatinAndCyrillicSymbolInWordCheck_title;
    public static String LatinAndCyrillicSymbolInWordCheck_description;
    public static String LatinAndCyrillicSymbolInWordCheck_message;
    public static String LatinAndCyrillicSymbolInWordCheck_excludeWords;
    public static String LatinAndCyrillicSymbolInWordCheck_allowTrailing;
    public static String MissingVariablesDescriptionCheck_title;
    public static String MissingVariablesDescriptionCheck_description;
    public static String MissingVariablesDescriptionCheck_message;
    public static String CanonicalSpellingKeywordsCheck_title;
    public static String CanonicalSpellingKeywordsCheck_description;
    public static String CanonicalSpellingKeywordsCheck_message;
    public static String CrazyMultilineStringCheck_title;
    public static String CrazyMultilineStringCheck_description;
    public static String CrazyMultilineStringCheck_message;
    public static String ServerCallsInFormEventsCheck_title;
    public static String ServerCallsInFormEventsCheck_description;
    public static String ServerCallsInFormEventsCheck_message;

    public static String WrongUseFunctionProceedWithCallCheck_title;
    public static String WrongUseFunctionProceedWithCallCheck_description;
    public static String WrongUseFunctionProceedWithCallCheck_message;

    public static String SeveralCompilerDirectivesCheck_title;
    public static String SeveralCompilerDirectivesCheck_description;
    public static String SeveralCompilerDirectivesCheck_message_variable;
    public static String SeveralCompilerDirectivesCheck_message_method;

    public static String TransferringParametersBetweenClientAndServerCheck_title;
    public static String TransferringParametersBetweenClientAndServerCheck_description;
    public static String TransferringParametersBetweenClientAndServerCheck_message;

    public static String DuplicatedInsertionIntoCollectionCheck_title;
    public static String DuplicatedInsertionIntoCollectionCheck_description;
    public static String DuplicatedInsertionIntoCollectionCheck_message;

    public static String NestedFunctionInParametersCheck_title;
    public static String NestedFunctionInParametersCheck_description;
    public static String NestedFunctionInParametersCheck_message;
    public static String NestedFunctionInParametersCheck_message_without_name;
    public static String NestedFunctionInParametersCheck_method;
    public static String NestedFunctionInParametersCheck_constructor;
    public static String NestedFunctionInParametersCheck_allowOneliner;
    public static String NestedFunctionInParametersCheck_allowedMethodNames;

    public static String InCorrectLineBreakCheck_title;
    public static String InCorrectLineBreakCheck_description;
    public static String InCorrectLineBreakCheck_message;
    public static String InCorrectLineBreakCheck_checkFirstSymbol;
    public static String InCorrectLineBreakCheck_listOfIncorrectFirstSymbol;
    public static String InCorrectLineBreakCheck_checkLastSymbol;
    public static String InCorrectLineBreakCheck_listOfIncorrectLastSymbol;

    public static String BackgroundJobExecuteCallCheck_Title;
    public static String BackgroundJobExecuteCallCheck_Description;
    public static String BackgroundJobExecuteCallCheck_Issue;

    public static String FindRowServerCheck_Title;
    public static String FindRowServerCheck_Description;
    public static String FindRowServerCheck_Issue;

    public static String FormContextServerCallInEventHandlerCheck_Title;
    public static String FormContextServerCallInEventHandlerCheck_Description;
    public static String FormContextServerCallInEventHandlerCheck_Issue;
    public static String FormContextServerCallInEventHandlerCheck_Parameter;

    public static String FormDataByValueToServerCheck_Title;
    public static String FormDataByValueToServerCheck_Description;
    public static String FormDataByValueToServerCheck_Issue;

    public static String FormRowActivationWaitHandlerCheck_Title;
    public static String FormRowActivationWaitHandlerCheck_Description;
    public static String FormRowActivationWaitHandlerCheck_Issue;
    public static String FormRowActivationWaitHandlerCheck_ItemChangeIssue;
    public static String FormRowActivationWaitHandlerCheck_ServerCallIssue;

    public static String NotifyCallAfterObjectChange_Title;
    public static String NotifyCallAfterObjectChange_Description;
    public static String NotifyCallAfterObjectChange_Issue;

    public static String NotifyCallInAfterWriteEventCheck_Title;
    public static String NotifyCallInAfterWriteEventCheck_Description;
    public static String NotifyCallInAfterWriteEventCheck_Issue;

    public static String FillCheckProcessingPropertiesArrayModificationCheck_Title;
    public static String FillCheckProcessingPropertiesArrayModificationCheck_Description;
    public static String FillCheckProcessingPropertiesArrayModificationCheck_DeleteIssue;
    public static String FillCheckProcessingPropertiesArrayModificationCheck_AddIssue;
    public static String FillCheckProcessingPropertiesArrayModificationCheck_IndexSetIssue;
    public static String FillCheckProcessingPropertiesArrayModificationCheck_CalledMethodChangeArrayIssue;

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
