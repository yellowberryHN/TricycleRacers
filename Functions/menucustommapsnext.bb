Function menucustommapsnext%()
    If (menucustommapsselected = Null) Then
        menucustommapsselected = (First menucustommap)
    EndIf
    If (menucustommapsselected = Null) Then
        Return $00
    EndIf
    menucustommapsselected = (After menucustommapsselected)
    If (menucustommapsselected = Null) Then
        menucustommapsselected = (First menucustommap)
    EndIf
    menuupdatecustommapsgadget(menucustommapsselected)
    Return $00
End Function
