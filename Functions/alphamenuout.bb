Function alphamenuout$(arg0%)
    Local local0.alphagui
    Local local1.alphamenu
    If (arg0 = $00) Then
        local0 = (First alphagui)
    Else
        local0 = (Object.alphagui arg0)
    EndIf
    If (local0 = Null) Then
        Return ""
    EndIf
    local1 = local0\Field8
    If (local1 = Null) Then
        Return ""
    EndIf
    local0\Field8 = Null
    Return local1\Field1
    Return ""
End Function
