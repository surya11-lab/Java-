import log.Singletonlog;

public class SomeService {
     public void performTask() {
        Singletonlog.INSTANCE.loginfo("Task started successfulluy in SomeService.");
        Singletonlog.INSTANCE.loginfo("Task completed in SomeService.");

    }
}

