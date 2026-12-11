package com.sync30.intervention;
import java.text.SimpleDateFormat;
import java.util.*;
final class StampText {
 static Locale locale(int lang){return new Locale[]{Locale.FRANCE,Locale.UK,new Locale("es","ES"),Locale.GERMANY}[lang];}
 static String gps(double lat,double lon){return Double.isFinite(lat)&&Double.isFinite(lon)?String.format(Locale.US,"%.4f, %.4f",lat,lon):"";}
 static String date(long at,int lang){String pattern=lang==3?"dd.MM.yyyy • HH:mm:ss": "dd/MM/yyyy • HH:mm:ss";return new SimpleDateFormat(pattern,locale(lang)).format(new Date(at));}
 static long captureTime(String raw,String offset,long fallback){if(raw==null)return fallback;try{boolean hasOffset=offset!=null&&offset.matches("[+-][0-9]{2}:[0-9]{2}");SimpleDateFormat f=new SimpleDateFormat(hasOffset?"yyyy:MM:dd HH:mm:ssXXX":"yyyy:MM:dd HH:mm:ss",Locale.ROOT);f.setLenient(false);Date parsed=f.parse(raw+(hasOffset?offset:""));long at=parsed.getTime();return at>0&&at<=fallback+60000&&at>=fallback-86400000?at:fallback;}catch(Exception ex){return fallback;}}
}