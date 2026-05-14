package sit333_task9;

import org.junit.Assert;
import org.junit.Test;

public class TaskStatusCheckerTest {

    @Test
    public void testSubmittedTaskStatus() {
        TaskStatusChecker checker = new TaskStatusChecker();
        String result = checker.checkStatus("TASK101");
        Assert.assertEquals("Submitted", result);
    }

    @Test
    public void testCompletedTaskStatus() {
        TaskStatusChecker checker = new TaskStatusChecker();
        String result = checker.checkStatus("TASK102");
        Assert.assertEquals("Completed Wrong", result);
    }

    @Test
    public void testResubmitRequiredStatus() {
        TaskStatusChecker checker = new TaskStatusChecker();
        String result = checker.checkStatus("TASK103");
        Assert.assertEquals("Resubmit Required", result);
    }

    @Test
    public void testEmptyTaskId() {
        TaskStatusChecker checker = new TaskStatusChecker();
        String result = checker.checkStatus("");
        Assert.assertEquals("Invalid Task ID", result);
    }

    @Test
    public void testUnknownTaskId() {
        TaskStatusChecker checker = new TaskStatusChecker();
        String result = checker.checkStatus("TASK999");
        Assert.assertEquals("Task Not Found", result);
    }
}