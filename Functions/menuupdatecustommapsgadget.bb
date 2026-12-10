Function menuupdatecustommapsgadget%(arg0.menucustommap)
    If (arg0 = Null) Then
        alphasetvalue("custommaps", "-1", "")
        Return $00
    EndIf
    If (arg0\Field0 <> "") Then
        alphasetvalue("custommaps", "-1", left(arg0\Field0, (len(arg0\Field0) - $01)))
    Else
        alphasetvalue("custommaps", "-1", "")
    EndIf
    Return $00
End Function
