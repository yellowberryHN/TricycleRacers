Function playeraddcomputers%(arg0%)
    Local local0%
    Local local1%
    Local local2%
    Local local3%
    Local local4.player
    For local0 = $01 To arg0 Step $01
        Repeat
            local1 = $01
            local2 = rand($00, $09)
            local3 = $00
            For local4 = Each player
                local3 = (local3 + $01)
                If (local4\Field1 = local2) Then
                    local1 = $00
                EndIf
            Next
            If (local3 > $0A) Then
                Return $00
            EndIf
        Until (local1 = $01)
        playernew("", local2, $00, $00, $00, $00)
    Next
    Return $00
End Function
