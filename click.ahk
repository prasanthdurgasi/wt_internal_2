#Persistent  ; Keeps the script running
#SingleInstance Force  ; Prevents multiple instances
SetBatchLines, -1  ; Runs as fast as possible
CoordMode, Mouse, Screen  ; Uses screen coordinates

; Define eight sets of coordinates using variables
coords1_x := 472,  coords1_y := 455
coords2_x := 1110,  coords2_y := 451
coords3_x := 1737, coords3_y := 454
coords4_x := 486, coords4_y := 952
coords5_x := 1105,  coords5_y := 955
coords6_x := 1739,  coords6_y := 959


F1::  ; Press F1 to start
    Loop, 2 {  ; Run exactly 2 times
        MouseMove, coords1_x, coords1_y, 2
        Sleep, 1
        Click

        MouseMove, coords2_x, coords2_y, 2
        Sleep, 1
        Click

        MouseMove, coords3_x, coords3_y, 2
        Sleep, 1
        Click

        MouseMove, coords4_x, coords4_y, 2
        Sleep, 1
        Click

        MouseMove, coords5_x, coords5_y, 2
        Sleep, 1
        Click

        MouseMove, coords6_x, coords6_y, 2
        Sleep, 1
        Click

       
    }
return
