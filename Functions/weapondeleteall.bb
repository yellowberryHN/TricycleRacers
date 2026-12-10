Function weapondeleteall%()
    Local local0.weapon
    For local0 = Each weapon
        weapondelete(local0)
    Next
    Return $00
End Function
