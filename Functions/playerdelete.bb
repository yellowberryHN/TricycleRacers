Function playerdelete%(arg0.player)
    freeentity(arg0\Field4)
    freeentity(arg0\Field11)
    freeentity(arg0\Field5)
    emitterdelete(arg0\Field41)
    Delete arg0
    Return $00
End Function
