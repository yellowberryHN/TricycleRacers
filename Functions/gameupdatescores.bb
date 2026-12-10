Function gameupdatescores%()
    Local local0.player
    Local local1.player
    Local local2.player
    Local local3%
    Local local4.player
    Local local5.player
    Local local6%
    local0 = Null
    For local1 = Each player
        If (local1\Field42 = $00) Then
            local0 = local1
            Exit
        EndIf
    Next
    If (local0 <> Null) Then
        local0 = (Before local0)
        If (local0 = Null) Then
            local0 = (First player)
        EndIf
        For local1 = Each player
            If (local1\Field42 = $00) Then
                local1\Field42 = (local0\Field42 + ((local1\Field38 + $01) * $0A))
            EndIf
        Next
    EndIf
    local2 = (First player)
    local3 = $01
    While (local3 <> 0)
        local3 = $00
        local4 = (Last player)
        While (local4 <> local2)
            local5 = (Before local4)
            If (local5 = Null) Then
                Exit
            EndIf
            If (local4\Field42 < local5\Field42) Then
                Insert local5 After local4
                local3 = $01
            Else
                local4 = local5
            EndIf
        Wend
        local2 = (After local4)
    Wend
    local6 = $00
    For local1 = Each player
        local1\Field38 = local6
        local6 = (local6 + $01)
    Next
    For local1 = Each player
        Select local1\Field38
            Case $00
                local1\Field43 = $0E
            Case $01
                local1\Field43 = $0A
            Case $02
                local1\Field43 = $08
            Case $03
                local1\Field43 = $05
            Case $04
                local1\Field43 = $04
            Case $05
                local1\Field43 = $02
            Case $06
                local1\Field43 = $01
            Default
                local1\Field43 = $00
        End Select
        local1\Field44 = (local1\Field44 + local1\Field43)
    Next
    Return $00
End Function
