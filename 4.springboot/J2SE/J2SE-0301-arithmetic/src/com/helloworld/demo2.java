package com.helloworld;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class demo2 {

    public static String longestPalindrome(String s) {
        int length = s.length();
        if(length == 0 || length ==1) {
            return "";
        }
        if(length == 2) {
            if(s.indexOf(0) == s.indexOf(1)) {
                return s;
            }else {
                return "";
            }
        }else {
            int max = 0,size = 0;
            Set<String> set = new HashSet<String>();
            for(int i=0; i<length-1; i++) {
                size = 0;
                for(int j=i+1; j<length; j++) {
                    if(s.indexOf(i) == s.indexOf(j)) {
                        int a = j-i+2;
                        if(max < a) {
                            max = a;
                            set.add(s.substring(i, j+1));
                            break;
                        }
                    }
                }
            }
            if(max == 0) {
                return "";
            }else {
                Iterator<String> it = set.iterator();
                while(it.hasNext()) {
                    String demo = it.next();
                    if(demo.length() == max) {

                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        String s = "babad";
        String num = longestPalindrome(s);
        System.out.println(num);
    }

}
