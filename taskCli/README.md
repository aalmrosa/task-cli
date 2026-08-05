# TaskCli 
Project used to track and manage tasks. Based on the project difinition at [Task Tracker CLI](https://roadmap.sh/projects/task-tracker).

The application accepts the following arguments:  
|Command|Description|
|---|---|
`add` `"[description]"` | Creates a new task with the given description.
`update` `[id]` `"[description]"` | Updates the task with the given id, if present, with the given description.
`delete` `[id]` | Deletes the task with the given id.
`mark-in-progress` `[id]` | Marks the task with the given id with the status "in-progress".
`mark-done` `[id]` | Marks the task with the given id with the status "done".
`list` | Lists all tasks currently stored in the tasks.json file
`list` `[status]`| Lists all tasks with the given status.

Arguments can be passed to the application through two ways: 
### 1. With Command Line Arguments 
The application can be initialized through executing `java src/TaskCli.java` in a terminal. 
```
java src/TaskCli.java add "This is an example."
> Task added successfully. (ID 0)
```
The above code would result in a new entry in the `src/tasks.json` file, with the description of "This is an example".

### 2. Without Command Line Arguments
The application can also be initialized without any arguments, which will initialize a main loop, allowing the user to perform multiple consequent operations before stopping the application. The Arguments remain the same, with the addition of `quit`, which would stop the main loop and the application. the `src/tasks.json` file is updated with each iteration of the loop.

```
add "Loop Example"
> Task added successfully. (ID 0)
update 0 "Updated Loop Example."
> Task description updated.
list todo
> {"id":0,"description":"Updated Loop Example.","status":"todo","createdAt":"2026-08-04T23:56:45","updatedAt":"2026-08-04T23:56:45"}

```
