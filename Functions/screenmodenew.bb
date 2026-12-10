Function screenmodenew%()
    screenmodeload()
    If (screenmodewindow <> $01) Then
        screenmodewindow = $00
    EndIf
    graphics3d(screenmodewidth, screenmodeheight, screenmodedepth, ($01 + screenmodewindow))
    Return $00
End Function
