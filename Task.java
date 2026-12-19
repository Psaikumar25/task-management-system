public class Task {
        private int taskId;
        private String taskName;
        private boolean completed;
        
        public Task(int taskId, String taskName){
            this.taskId=taskId;
            this.taskName=taskName;
            this.completed=false;
        }

        public void displayTask(){
            System.out.println(taskName);
        }
}
