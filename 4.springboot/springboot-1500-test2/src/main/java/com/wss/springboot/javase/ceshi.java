package com.wss.springboot.javase;

import java.util.ArrayList;

public class ceshi {

    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(4);
        list.add(5);
        list.add(6);

        list.remove((Integer)4);

        for(int i=0; i<list.size(); i++){
            System.out.println(list.get(i));
        }

    }

}
