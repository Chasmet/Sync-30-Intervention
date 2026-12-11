package com.sync30.intervention;
import android.graphics.*;
import android.text.*;
final class PhotoStamp {
 private static StaticLayout layout(String text,TextPaint paint,int width,int maxLines){
  return StaticLayout.Builder.obtain(text,0,text.length(),paint,width).setIncludePad(false).setMaxLines(maxLines).setEllipsize(TextUtils.TruncateAt.END).setEllipsizedWidth(width).build();
 }
 private static TextPaint paint(float size,int color,boolean bold){TextPaint p=new TextPaint(Paint.ANTI_ALIAS_FLAG);p.setTextSize(size);p.setColor(color);if(bold)p.setTypeface(Typeface.create(Typeface.DEFAULT,Typeface.BOLD));return p;}
 static Bitmap render(Bitmap src,String brand,String date,String address,String missing,String gps,String id){
  int w=src.getWidth(),h=src.getHeight(),pad=Math.max(10,Math.round(w*.025f)),gap=Math.max(4,pad/3);
  int width=Math.max(1,w-2*pad);
  StaticLayout title=layout(brand.trim().isEmpty()?"Sync 30 Intervention":brand.trim(),paint(Math.max(15,w*.040f),Color.WHITE,true),width,2);
  StaticLayout place=layout(address.trim().isEmpty()?missing:address.trim(),paint(Math.max(13,w*.032f),Color.WHITE,true),width,3);
  StaticLayout time=layout(date,paint(Math.max(12,w*.028f),0xffe6f0ee,false),width,2);
  String ref=(gps.isEmpty()?"":"GPS : "+gps+"  •  ")+"#"+id;
  StaticLayout details=layout(ref,paint(Math.max(10,w*.022f),0xffb7d1ca,false),width,2);
  int stripe=Math.max(3,Math.round(w*.005f));
  int footer=2*pad+stripe+title.getHeight()+place.getHeight()+time.getHeight()+details.getHeight()+gap*3;
  Bitmap result=Bitmap.createBitmap(w,h+footer,Bitmap.Config.ARGB_8888);
  Canvas c=new Canvas(result);c.drawColor(0xff102b28);c.drawBitmap(src,0,0,null);
  Paint bar=new Paint();bar.setColor(0xff37a887);c.drawRect(0,h,w,h+stripe,bar);
  c.save();c.translate(pad,h+stripe+pad);title.draw(c);c.translate(0,title.getHeight()+gap);time.draw(c);c.translate(0,time.getHeight()+gap);place.draw(c);c.translate(0,place.getHeight()+gap);details.draw(c);c.restore();
  return result;
 }
}