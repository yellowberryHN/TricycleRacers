Dialect "secure"

Global screenmodedepth%
Global screenmodeheight%
Global screenmodemode%
Global screenmodewidth%
Global screenmodewindow%

Function screenmodeload%()
    Local local0%
    Local local1%
    Local local2%
    If (filetype("Setup.ini") = $01) Then
        local0 = openfile("Setup.ini")
        If (local0 <> $00) Then
            screenmodewidth = (Int readline(local0))
            screenmodeheight = (Int readline(local0))
            screenmodedepth = (Int readline(local0))
            screenmodewindow = (Int readline(local0))
            closefile(local0)
        Else
            screenmodewidth = $280
            screenmodeheight = $1E0
            screenmodedepth = $10
            screenmodewindow = $00
        EndIf
    Else
        screenmodewidth = $280
        screenmodeheight = $1E0
        screenmodedepth = $10
        screenmodewindow = $00
    EndIf
    If (screenmodewindow <> $01) Then
        screenmodewindow = $00
    EndIf
    local1 = countgfxmodes()
    screenmodemode = $01
    For local2 = $01 To local1 Step $01
        If (gfxmodewidth(local2) = screenmodewidth) Then
            If (gfxmodeheight(local2) = screenmodeheight) Then
                If (gfxmodedepth(local2) = screenmodedepth) Then
                    screenmodemode = local2
                EndIf
            EndIf
        EndIf
    Next
    screenmodesave(screenmodemode)
    Return screenmodemode
    Return $00
End Function

Function screenmodenew%()
    screenmodeload()
    If (screenmodewindow <> $01) Then
        screenmodewindow = $00
    EndIf
    graphics3d(screenmodewidth, screenmodeheight, screenmodedepth, ($01 + screenmodewindow))
    Return $00
End Function

Function screenmodesave%(arg0%)
    Local local0%
    screenmodewidth = gfxmodewidth(arg0)
    screenmodeheight = gfxmodeheight(arg0)
    screenmodedepth = gfxmodedepth(arg0)
    local0 = writefile("Setup.ini")
    If (local0 <> $00) Then
        writeline(local0, (Str screenmodewidth))
        writeline(local0, (Str screenmodeheight))
        writeline(local0, (Str screenmodedepth))
        writeline(local0, (Str screenmodewindow))
        closefile(local0)
    EndIf
    Return $00
End Function
