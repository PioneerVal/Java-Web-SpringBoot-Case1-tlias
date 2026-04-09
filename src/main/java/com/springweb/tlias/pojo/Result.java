package com.springweb.tlias.pojo;

//统一结果返回类
/*
    请求成功使用静态方法success
    请求失败使用静态方法error
* */
public class Result {

    private int code;
    private String msg;
    private Object data;


    public Result() {
    }

    public Result(int code, String msg, Object data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    //成功但没有返回体的方法
    public static Result success(String msg){
        return new Result(1,msg,null);
    }

    //成功有返回体的方法
    public static Result success(String msg,Object[] objects){
        return new Result(1,msg,objects);
    }

    //失败返回的方法
    public static Result error(String msg){
        return new Result(0,msg,null);
    }


    /**
     * 获取
     * @return code
     */
    public int getCode() {
        return code;
    }

    /**
     * 设置
     * @param code
     */
    public void setCode(int code) {
        this.code = code;
    }

    /**
     * 获取
     * @return msg
     */
    public String getMsg() {
        return msg;
    }

    /**
     * 设置
     * @param msg
     */
    public void setMsg(String msg) {
        this.msg = msg;
    }

    /**
     * 获取
     * @return data
     */
    public Object getData() {
        return data;
    }

    /**
     * 设置
     * @param data
     */
    public void setData(Object data) {
        this.data = data;
    }

    public String toString() {
        return "Result{code = " + code + ", msg = " + msg + ", data = " + data + "}";
    }
}
