package com.lazyxu.renamehelp.krename;

import com.lazyxu.renamehelp.qrenameback.Log;

import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * User:Lazy_xu
 * Date:2024/05/21
 * Description:
 * FIXME
 */
public class QRenameUtils {

    private static String folderPath = "D:\\work\\pure1\\lib_flavors\\src\\xhxi";


    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(10);


        Log.show("关闭线程池，不再接受新任务，但会执行完所有已提交的任务");
        executorService.shutdown();
    }
}
