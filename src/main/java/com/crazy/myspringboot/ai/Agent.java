package com.crazy.myspringboot.ai;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Agent {
    /**
     * ZIP文件名提取的正则表达式模式。
     * 格式为: "filename.zip"
     * 捕获组1: 文件名主体 (不含扩展名)
     * 注意: 此Pattern为线程安全的常量，可重复使用。
     */
    private static final Pattern ZIP_FILE_NAME_PATTERN = Pattern.compile(
            "([\\w\\-.]+)\\.zip$", Pattern.CASE_INSENSITIVE);
    public static void main(String[] args) {
        final String pathString = "数字编号_字母编号/版本号/script/xx.zip";
        String zipFilename = getZipFileNameWithoutExtension(pathString);
        System.out.println(zipFilename);
        String fullPath = "/home/arb/data/temp/sqlscript/unzip/mwp/20260204_01_001/Pasor/NCORE_SEQ_SIT/dev/pre_release/DDL/testDDL.sql";

        // 定义要去掉的前缀
        String prefix = "/home/arb/data/temp/sqlscript/unzip/mwp/20260204_01_001/Pasor";

        // 检查路径是否以该前缀开头，如果是，则截取剩余部分
        if (fullPath.startsWith(prefix)) {
            // +1 是为了去掉前缀后面的那个 '/'
            String relativePath = fullPath.substring(prefix.length() +  1);
            System.out.println(relativePath);

            String[] parts = relativePath.split("/");
            System.out.println("原始分割数组: " + Arrays.toString(parts));

            //解析路径
            DevopsScriptEntity devopsScriptEntity = new DevopsScriptEntity();
            devopsScriptEntity.setDbSchema(parts[0]);
            devopsScriptEntity.setResDbUserName(parts[1]);
            devopsScriptEntity.setType(parts[2]);
            devopsScriptEntity.setScriptType(parts[3]);
        } else {
            // 如果不匹配前缀，可以原样输出或处理
            System.out.println(fullPath);
        }
    }

    /**
     * 从给定的路径字符串中提取 .zip 文件的名称（不含 .zip 扩展名）。
     *
     * @param filePath 包含 .zip 文件路径的字符串。
     * @return 提取到的 .zip 文件名（不含扩展名），如果未找到则返回 null。
     */
    public static String getZipFileNameWithoutExtension(final String filePath) {
        if (filePath == null || filePath.isEmpty()) {
            // 阿里规范建议：方法参数校验失败时，可返回默认值或抛出异常，此处返回null
            return null;
        }

        // 按 '/' 或 '\' 分割路径，获取最后一部分
        final String[] parts = filePath.split("[/\\\\]");
        final String lastPart = parts[parts.length - 1];

        // 复用预先编译好的常量 PATTERN
        final Matcher matcher = ZIP_FILE_NAME_PATTERN.matcher(lastPart);

        // 查找匹配项
        if (matcher.find()) {
            // matcher.group(1) 返回第一个括号内的捕获组，即文件名部分
            return matcher.group(1);
        }
        // 未找到匹配项
        return null;
    }


}
