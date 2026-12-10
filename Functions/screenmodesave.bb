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
