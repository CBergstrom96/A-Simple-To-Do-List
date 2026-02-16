package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

void taskIsInitiallyIncomplete() {
  Task t = new Task(1, "Home", 2, 15, "Workout");
  assertFalse(t.isComplete());
}

@Test
void taskCompletedMethodReturnsTrue() {
  Task t = new Task(1, "Home", 2, 15, "Workout");
  t.taskCompleted();
  assertTrue(t.isComplete());
}

@Test
void getNicknameReturnsCorrectName() {
  Task t = new Task(1, "Home", 2, 15, "Workout");
  assertEquals("Workout", t.getNickname());
}

@Test
void addToListIncreasesSize() {
  TaskList list = new TaskList();
  list.addToList("Home", 2, 15, "Workout");
  assertEquals(1, list.listSize());
}

@Test
void completeTaskCompletesCorrectTask() {
  TaskList list = new TaskList();
  list.addToList("Home", 2, 15, "Workout");
  list.addToList("Middle Earth", 4, 11, "War");
  list.completeTask(1);
  assertFalse(list.getTask(0).isComplete());
  assertTrue(list.getTask(1).isComplete());
}

@Test
void clearEmptiesTaskListArray() {
  TaskList list = new TaskList();
  list.addToList("The Shire", 1, 1, "Birthday");
  assertEquals(1, list.listSize());
  list.clear();
  assertEquals(0, list.listSize());
}



}
