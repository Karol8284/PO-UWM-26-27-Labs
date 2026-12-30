public class Button {
    private ClickListener clickListener;

    public void setClickListener(ClickListener clickListener) {
        this.clickListener = clickListener;
    }

    public void click() {
        if (clickListener != null) {
            clickListener.onClick();
        }
    }
}
