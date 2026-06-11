package com.sominkor.salesminerals.util;

public class CodeUtil {



    public static String generateCode(String lastCode) {

        String[] parts =  getCodeParts(lastCode);

        String prefix = parts[0];

        if  (parts.length == 2) {
            int sequence = Integer.parseInt(parts[1]);
            return  prefix + "-"+ (sequence + 1);
        } else {
            String group = parts[1];
            int sequence = Integer.parseInt(parts[2]);

            return prefix + "-" + group + "-" + (sequence + 1);
        }
    }

    public static Boolean isGeneratedCode(String code, String newCode) {

        String[] codeParts = getCodeParts(code);
        String[] newCodeParts = getCodeParts(newCode);

        String prefix1 = codeParts[0];
        String prefix2 = newCodeParts[0];

        if  (codeParts.length == 2) {
            return  prefix1.equals(prefix2);
        } else {
            String code1 = prefix1+codeParts[1];
            String code2 = prefix2+newCodeParts[1];
            return  code1.equals(code2);
        }
    }



    public static String[] getCodeParts(String code) {

        String[] parts = code.split("-");

        if (parts.length != 3 && parts.length != 2) {
            throw new IllegalArgumentException("Code must have format <prefix>-<group>-<sequence>");
        }

        return parts;
    }


}
