package com.sync30.intervention;
import org.junit.Test;
import static org.junit.Assert.*;
public class StampTextTest {
 @Test public void coordinates(){assertEquals("48.6512, 2.1954",StampText.gps(48.651234,2.195432));assertEquals("",StampText.gps(Double.NaN,2));}
 @Test public void timeFallback(){assertEquals(12345L,StampText.captureTime(null,null,12345L));assertEquals(12345L,StampText.captureTime("bad",null,12345L));}
 @Test public void timeWithOffset(){long expected=java.time.Instant.parse("2026-12-11T14:18:00Z").toEpochMilli();assertEquals(expected,StampText.captureTime("2026:12:11 15:18:00","+01:00",expected+1000));}
}