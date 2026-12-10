Function powerupdeleteall%()
    Local local0.powerup
    For local0 = Each powerup
        powerupdelete(local0)
    Next
    Return $00
End Function
