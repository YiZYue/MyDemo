package com.pattern.行为型模式.迭代器模式;

//抽象聚合类
public interface StudentAggregate {
    //添加学生功能
    void addStudent(Student stu);
    //删除学生功能
    void removeStudent(Student stu);
    //获取迭代器对象功能
    StudentIterator getStudentIterator();
}
