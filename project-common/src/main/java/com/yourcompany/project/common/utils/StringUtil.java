package com.yourcompany.project.common.utils;

import cn.hutool.core.util.StrUtil;

import java.util.Collection;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringUtil extends StrUtil {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^1[3-9]\\d{9}$");
    private static final Pattern ID_CARD_PATTERN = Pattern.compile("^[1-9]\\d{5}(18|19|20)\\d{2}(0[1-9]|1[0-2])(0[1-9]|[12]\\d|3[01])\\d{3}[0-9Xx]$");

    public static boolean isBlank(CharSequence str) {
        return StrUtil.isBlank(str);
    }

    public static boolean isNotBlank(CharSequence str) {
        return StrUtil.isNotBlank(str);
    }

    public static boolean isEmpty(CharSequence str) {
        return StrUtil.isEmpty(str);
    }

    public static boolean isNotEmpty(CharSequence str) {
        return StrUtil.isNotEmpty(str);
    }

    public static String trim(String str) {
        return str == null ? null : str.trim();
    }

    public static String trimToEmpty(String str) {
        return str == null ? "" : str.trim();
    }

    public static String trimToNull(String str) {
        String trimmed = trim(str);
        return isEmpty(trimmed) ? null : trimmed;
    }

    public static String defaultIfBlank(String str, String defaultStr) {
        return isBlank(str) ? defaultStr : str;
    }

    public static String defaultIfEmpty(String str, String defaultStr) {
        return isEmpty(str) ? defaultStr : str;
    }

    public static boolean equals(String str1, String str2) {
        return str1 == null ? str2 == null : str1.equals(str2);
    }

    public static boolean equalsIgnoreCase(String str1, String str2) {
        return str1 == null ? str2 == null : str1.equalsIgnoreCase(str2);
    }

    public static String capitalize(String str) {
        return StrUtil.capitalize(str);
    }

    public static String uncapitalize(String str) {
        return StrUtil.uncapitalize(str);
    }

    public static String camelToUnderscore(String str) {
        if (isEmpty(str)) {
            return str;
        }
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (Character.isUpperCase(c)) {
                if (i > 0) {
                    result.append('_');
                }
                result.append(Character.toLowerCase(c));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    public static String underscoreToCamel(String str) {
        if (isEmpty(str)) {
            return str;
        }
        StringBuilder result = new StringBuilder();
        boolean nextUpper = false;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == '_') {
                nextUpper = true;
            } else {
                result.append(nextUpper ? Character.toUpperCase(c) : c);
                nextUpper = false;
            }
        }
        return result.toString();
    }

    public static String join(Collection<?> collection, String separator) {
        if (collection == null || collection.isEmpty()) {
            return "";
        }
        return StrUtil.join(separator, collection.toArray());
    }

    public static String join(Object[] array, String separator) {
        if (array == null || array.length == 0) {
            return "";
        }
        return StrUtil.join(separator, array);
    }

    public static String[] split(String str, String separator) {
        if (isEmpty(str)) {
            return new String[0];
        }
        return StrUtil.split(str, separator).toArray(new String[0]);
    }

    public static boolean contains(String str, String searchStr) {
        return str != null && searchStr != null && str.contains(searchStr);
    }

    public static boolean containsIgnoreCase(String str, String searchStr) {
        if (str == null || searchStr == null) {
            return false;
        }
        return str.toLowerCase().contains(searchStr.toLowerCase());
    }

    public static String substring(String str, int start, int end) {
        if (isEmpty(str)) {
            return str;
        }
        return StrUtil.sub(str, start, end);
    }

    public static String replace(String str, String searchStr, String replacement) {
        if (isEmpty(str) || isEmpty(searchStr)) {
            return str;
        }
        return str.replace(searchStr, replacement);
    }

    public static String replaceIgnoreCase(String str, String searchStr, String replacement) {
        if (isEmpty(str) || isEmpty(searchStr)) {
            return str;
        }
        Pattern pattern = Pattern.compile(searchStr, Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(str);
        return matcher.replaceAll(Matcher.quoteReplacement(replacement));
    }

    public static boolean isEmail(String str) {
        return isNotBlank(str) && EMAIL_PATTERN.matcher(str).matches();
    }

    public static boolean isPhone(String str) {
        return isNotBlank(str) && PHONE_PATTERN.matcher(str).matches();
    }

    public static boolean isIdCard(String str) {
        return isNotBlank(str) && ID_CARD_PATTERN.matcher(str).matches();
    }

    public static boolean isNumeric(String str) {
        if (isEmpty(str)) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isAlpha(String str) {
        if (isEmpty(str)) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isLetter(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isAlphanumeric(String str) {
        if (isEmpty(str)) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isLetterOrDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static String mask(String str, int start, int end, char maskChar) {
        if (isEmpty(str) || start < 0 || end > str.length() || start >= end) {
            return str;
        }
        StringBuilder result = new StringBuilder(str);
        for (int i = start; i < end; i++) {
            result.setCharAt(i, maskChar);
        }
        return result.toString();
    }

    public static String maskPhone(String phone) {
        if (isPhone(phone)) {
            return mask(phone, 3, 7, '*');
        }
        return phone;
    }

    public static String maskEmail(String email) {
        if (isEmail(email)) {
            int atIndex = email.indexOf('@');
            if (atIndex > 2) {
                return mask(email, 1, atIndex - 1, '*');
            }
        }
        return email;
    }

    public static String maskIdCard(String idCard) {
        if (isIdCard(idCard)) {
            return mask(idCard, 6, 14, '*');
        }
        return idCard;
    }
}
