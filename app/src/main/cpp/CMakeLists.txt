cmake_minimum_required(VERSION 3.22.1)

project(native-lib)

find_package(game-text-input REQUIRED CONFIG)

add_library(${CMAKE_PROJECT_NAME} SHARED
    native-lib.cpp
)

target_link_libraries(${CMAKE_PROJECT_NAME}
        game-text-input::game-text-input
        android
        log
)