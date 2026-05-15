package com.ai.jksauto.utils;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class CmdExecutor {

    private BufferedWriter cmdWriter = null;
    private BufferedReader cmdReader = null;
    private BufferedReader resultReader = null;
    private String lastResult;

    public CmdExecutor(){}

    public void doIt(String cmd, final CmdCallback cmdCallback){
        try {
//            final Process process = Runtime.getRuntime().exec("java -help");
            final Process process = Runtime.getRuntime().exec(cmd);
            new Thread() {
                public void run() {
                    try {
                        //写入命令
                        cmdWriter = new BufferedWriter(new OutputStreamWriter(process.getOutputStream(), "GBK"));

                        //接收过程命令
                        cmdReader = new BufferedReader(new InputStreamReader(process.getErrorStream(), "GBK"));
                        String computerCmd;
                        while ((computerCmd = cmdReader.readLine()) != null) {
//                            Log.show("过程返回指令：" + computerCmd);
                            cmdCallback.onCmdRead(computerCmd);
                        }

                        //执行结果
                        resultReader = new BufferedReader(new InputStreamReader(process.getInputStream(), "GBK"));
                        String result;
                        StringBuffer stringBuffer = new StringBuffer("");
                        while ((result = resultReader.readLine()) != null) {
                            Log.show("执行结果：" + result);
                            stringBuffer.append(result);
                        }
                        lastResult = stringBuffer.toString();
                        cmdCallback.onCmdFinish(lastResult);
                    } catch (Throwable t) {
                        cmdCallback.onCmdError(t);
                        t.printStackTrace();
                    } finally {
                        try {
                            if (cmdWriter != null) {
                                cmdWriter.flush();
                                cmdWriter.close();
                            }
                            if(cmdReader != null){
                                cmdReader.close();
                            }
                            if(resultReader != null){
                                resultReader.close();
                            }
                        } catch (Throwable t){
                            t.printStackTrace();
                        }
                    }
                }
            }.start();
        } catch (Throwable t) {
            t.printStackTrace();
            cmdCallback.onCmdError(t);
        }
    }

    public void inputCmd(String cmd) throws Throwable{
        cmdWriter.write(cmd);
        cmdWriter.newLine();
        cmdWriter.flush();
    }


    public interface CmdCallback{

        void onCmdRead(String callbackCmd) throws Throwable;
        void onCmdFinish(String result);

        void onCmdError(Throwable t);
    }
}
