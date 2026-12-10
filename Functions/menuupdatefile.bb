Function menuupdatefile%(arg0$)
    Local local0%
    Local local1$
    menufilepath = arg0
    local0 = readdir(arg0)
    menuallfiles = ""
    Repeat
        local1 = nextfile(local0)
        If (local1 = "") Then
            Exit
        EndIf
        If (((local1 <> ".") And (local1 <> "..")) <> 0) Then
            menuallfiles = ((menuallfiles + local1) + "|")
        EndIf
    Forever
    If (menuallfiles <> "") Then
        alphasetvalue("file", "0", left(menuallfiles, (len(menuallfiles) - $01)))
        menufile = alphagettext(menuallfiles, $00)
        alphasetvalue("filename", menufile, "/*-!#?%&/()")
    Else
        alphasetvalue("file", "0", "")
        menufile = ""
        alphasetvalue("filename", menufile, "/*-!#?%&/()")
    EndIf
    Return $00
End Function
