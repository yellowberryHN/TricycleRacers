Function alphagetfilename$(arg0$, arg1$)
    If (filetype(arg1) = $01) Then
        Return arg1
    Else
        Return (alphagetdir(arg0) + alphaloadonlygetfile(arg1))
    EndIf
    Return ""
End Function
