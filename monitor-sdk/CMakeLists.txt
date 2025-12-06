cmake_minimum_required(VERSION 3.10.2)

project("monitor-lib")

add_library(
        monitor-lib
        SHARED
        src/main/cpp/monitor-lib.cpp)

find_library(
        log-lib
        log)

target_link_libraries(
        monitor-lib
        ${log-lib})