Function alphamenuget$(arg0%)
    Local local0.alphagui
    If (arg0 = $00) Then
        local0 = (First alphagui)
    Else
        local0 = (Object.alphagui arg0)
    EndIf
    If (local0 = Null) Then
        Return ""
    EndIf
    Return local0\Field6\Field1
    Return ""
End Function
