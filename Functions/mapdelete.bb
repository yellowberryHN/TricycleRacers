Function mapdelete%()
    Local local0%
    Local local1.player
    If (mapentity <> $00) Then
        freeentity(mapentity)
        mapentity = $00
    EndIf
    If (local0 <> $00) Then
        freebrush(local0)
        local0 = $00
    EndIf
    For local1 = Each player
        local1\Field31 = $00
    Next
    Return $00
End Function
