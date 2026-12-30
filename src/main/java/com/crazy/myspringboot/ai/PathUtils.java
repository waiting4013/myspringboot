package com.crazy.myspringboot.ai;

import java.nio.file.Paths;
import java.nio.file.Path;

public class PathUtils {

    /**
     * 拼接两个路径，自动处理末尾斜杠和系统分隔符
     * 示例:
     * join("bdbdata/core_pdbd3", "pos_release/DML") -> "bdbdata/core_pdbd3/pos_release/DML"
     * join("bdbdata/core_pdbd3/", "pos_release/DML") -> "bdbdata/core_pdbd3/pos_release/DML" (自动去重)
     */
    public static String joinPaths(String path1, String path2) {
        if (path1 == null || path2 == null) {
            throw new IllegalArgumentException("路径不能为 null");
        }

        // Paths.get 会自动处理 path1 末尾是否有分隔符的情况
        Path fullPath = Paths.get(path1, path2);

        // 转换为字符串返回 (注意：在 Windows 上会是反斜杠 \，如果需要强制正斜杠请看方案二)
        return fullPath.toString();
    }

    public static void main(String[] args) {
        String p1 = "/bdbdata/core_pdbd3/";
        String p2 = "/pos_release/DML/xx.zip";

        // 测试不带斜杠
        System.out.println(joinPaths(p1, p2));
        // 输出 (Linux/Mac): bdbdata/core_pdbd3/pos_release/DML

        // 测试带斜杠
        System.out.println(joinPaths(p1 + "/", p2));
        // 输出 (Linux/Mac): bdbdata/core_pdbd3/pos_release/DML (结果一样，没有双斜杠)
    }
}
