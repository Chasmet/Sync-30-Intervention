package com.sync30.intervention;
public final class Rules {
 public static int priority(int size, boolean danger) {return danger?2:size==2?1:0;}
 public static int staff(int size) {return Math.max(1,Math.min(3,size+1));}
 public static boolean nearby(double lat,double lon,double a,double b) {
 double x=Math.toRadians(a-lat),y=Math.toRadians(b-lon);double h=Math.sin(x/2)*Math.sin(x/2)+Math.cos(Math.toRadians(lat))*Math.cos(Math.toRadians(a))*Math.sin(y/2)*Math.sin(y/2);
 return 6371000*2*Math.asin(Math.sqrt(Math.min(1,h)))<35;
 }
}