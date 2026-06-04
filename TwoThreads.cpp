/*
* Two threads counting up and down, once thread 1 is done counting up
* thread 2 will start counting down
*/
#include <iostream>
#include <thread>
#include <chrono>

void countUp() {
    std::cout <<"In countUp function"<< std::endl;
    return;
}
void countDown() {
    //Todo
    std::cout <<"in countDown function"<<std::endl;
    return;
}

int main() {
    std::cout<<"Starting Thread 1 to count up"<<std::endl;
    std::thread counterOne(countUp);
    counterOne.join();
    std::cout<<"Thread one is finished counting"<< std::endl;
    std::cout<<"Starting Thread 2 to count down"<< std::endl;
    std::thread counterTwo(countDown);
    counterTwo.join();
    return 0;
}