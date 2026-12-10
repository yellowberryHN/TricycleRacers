Function playersort%()
    Local local0.player
    Local local1%
    Local local2.player
    Local local3.player
    local0 = (First player)
    If (local0 = Null) Then
        Return $00
    EndIf
    local1 = $01
    While (local1 <> 0)
        local1 = $00
        local2 = (Last player)
        While (local2 <> local0)
            local3 = (Before local2)
            If (local3 = Null) Then
                Exit
            EndIf
            If (((local2\Field35 * tracklength) + local2\Field36) > ((local3\Field35 * tracklength) + local3\Field36)) Then
                Insert local3 After local2
                local1 = $01
            Else
                local2 = local3
            EndIf
        Wend
        local0 = (After local2)
    Wend
    Return $00
End Function
