Function menucustommapsprev%()
    If (menucustommapsselected = Null) Then
        menucustommapsselected = (Last menucustommap)
    EndIf
    menucustommapsselected = (Before menucustommapsselected)
    If (menucustommapsselected = Null) Then
        menucustommapsselected = (Last menucustommap)
    EndIf
    menuupdatecustommapsgadget(menucustommapsselected)
    Return $00
End Function
