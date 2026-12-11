package com.sync30.intervention;
import org.junit.Test;import static org.junit.Assert.*;
public class RulesTest{
 @Test public void priorities(){assertEquals(2,Rules.priority(0,true));assertEquals(1,Rules.priority(2,false));assertEquals(0,Rules.priority(1,false));}
 @Test public void staff(){assertEquals(1,Rules.staff(0));assertEquals(3,Rules.staff(2));}
 @Test public void duplicates(){assertTrue(Rules.nearby(48,2,48.0001,2));assertFalse(Rules.nearby(48,2,49,2));}
}