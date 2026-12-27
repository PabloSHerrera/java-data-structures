import org.junit.Test;
import org.junit.Before; 
import org.junit.After;

import static org.junit.Assert.assertEquals;

/** 
* InputValidator Tester. 
* 
* @author Jose Andres Auyon
* @since <pre>Jan 22, 2022</pre> 
* @version 1.0 
*/ 
public class InputValidatorTest {
    InputValidator validator = null;

@Before
public void before() throws Exception {
    validator = new InputValidator();
} 

@After
public void after() throws Exception {
    validator = null;
} 

/** 
* 
* Method: val_menu_entry(String x) 
* 
*/ 
@Test
public void testVal_menu_entry() throws Exception { 

    assertEquals(true, validator.val_menu_entry("1"));
    assertEquals(true, validator.val_menu_entry("6"));
    assertEquals(false, validator.val_menu_entry("0"));
    assertEquals(false, validator.val_menu_entry("9"));
    assertEquals(false, validator.val_menu_entry("not a number"));
}


} 
