package sit333_task9;

public class TaskStatusChecker {

    public String checkStatus(String taskId) {

        if (taskId == null || taskId.trim().isEmpty()) {
            return "Invalid Task ID";
        }

        switch (taskId) {
            case "TASK101":
                return "Submitted";

            case "TASK102":
                return "Completed";

            case "TASK103":
                return "Resubmit Required";

            default:
                return "Task Not Found";
        }
    }
}