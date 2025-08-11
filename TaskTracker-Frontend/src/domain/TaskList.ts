import Task from "./Task";

interface TaskList {
  id: string ;
  title: string;
  description: string | undefined;
  taskCount: number | undefined;
  progress: number | undefined;
  tasks: Task[] | undefined;
}
export default TaskList;
