Function menuupdatemaps%()
    Local local0%
    Local local1.gamerace
    Local local2$
    Local local3%
    local0 = $00
    For local1 = Each gamerace
        local0 = (local0 + $01)
    Next
    If (local0 > $0A) Then
        alphashow("addedup")
        alphashow("addeddown")
    Else
        alphahide("addedup")
        alphahide("addeddown")
        menucustomaddednum = $00
    EndIf
    local2 = ""
    local0 = $00
    local3 = $00
    local1 = menugetgamerace(menucustomaddednum)
    local0 = $00
    While (((local1 <> Null) And (local0 <= $09)) <> 0)
        local2 = ((local2 + local1\Field0) + "|")
        local1 = (After local1)
        local0 = (local0 + $01)
    Wend
    If (local2 <> "") Then
        alphasetvalue("custommapsadded", (Str (menuaddremovetrack - $01)), left(local2, (len(local2) - $01)))
    Else
        alphasetvalue("custommapsadded", "-1", "")
    EndIf
    Return $00
End Function
