package com.lowdragmc.lowdraglib2.editor.ui;

import com.lowdragmc.lowdraglib2.gui.ui.UIElement;

import java.util.ArrayList;
import java.util.List;

public class ViewContainer extends UIElement {
    public final List<View> views = new ArrayList<>();
    public View selected;

    public ViewContainer addView(View view) {
        if (view != null) {
            views.add(view);
            view.setViewContainer(this);
            addChild(view);
            if (selected == null) selected = view;
        }
        return this;
    }

    public ViewContainer addViews(View... views) {
        if (views != null) for (View view : views) addView(view);
        return this;
    }

    public ViewContainer selectView(View view) {
        if (view != null && views.contains(view)) selected = view;
        return this;
    }

    public boolean isViewSelected(View view) { return selected == view; }
    public boolean hasView(View view) { return views.contains(view); }
    public View getSelectedView() { return selected; }
}
