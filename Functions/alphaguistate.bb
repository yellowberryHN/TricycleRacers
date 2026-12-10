Function alphaguistate%(arg0%)
    Local local0.alphagui
    If (arg0 = $00) Then
        local0 = (First alphagui)
    Else
        local0 = (Object.alphagui arg0)
    EndIf
    If (local0 = Null) Then
        Return $00
    EndIf
    If (((local0\Field9 <> Null) And (local0\Field10 = Null)) <> 0) Then
        Return $01
    EndIf
    If (((local0\Field9 <> Null) And (local0\Field10 <> Null)) <> 0) Then
        Return $02
    EndIf
    If (((local0\Field9 = Null) And (local0\Field10 <> Null)) <> 0) Then
        Return $03
    EndIf
    Return $00
    Return $00
End Function
