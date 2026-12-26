package com.lowdragmc.lowdraglib2.gui.ui;

import org.appliedenergistics.yoga.YogaEdge;

public class Layout {
    public final UIElement element;

    public Layout(UIElement element) { this.element = element; }

    public Layout width(float v) { element.setSize(v, element.getSizeHeight()); return this; }
    public Layout height(float v) { element.setSize(element.getSizeWidth(), v); return this; }
    public Layout widthPercent(float v) { return this; }
    public Layout heightPercent(float v) { return this; }
    public Layout minWidth(float v) { return this; }
    public Layout minHeight(float v) { return this; }
    public Layout maxWidth(float v) { return this; }
    public Layout maxHeight(float v) { return this; }
    public Layout minWidthPercent(float v) { return this; }
    public Layout minHeightPercent(float v) { return this; }
    public Layout maxWidthPercent(float v) { return this; }
    public Layout maxHeightPercent(float v) { return this; }
    public Layout flex(float v) { return this; }
    public Layout flex(int v) { return flex((float) v); }
    public Layout flexGrow(float v) { return this; }
    public Layout flexShrink(float v) { return this; }
    public Layout flexBasis(float v) { return this; }
    public Layout flexDirection(Object v) { return this; }
    public Layout flexWrap(Object v) { return this; }
    public Layout justifyContent(Object v) { return this; }
    public Layout alignItems(Object v) { return this; }
    public Layout alignContent(Object v) { return this; }
    public Layout alignSelf(Object v) { return this; }
    public Layout positionType(Object v) { return this; }
    public Layout setPositionType(Object v) { return this; }
    public Layout left(float v) { return this; }
    public Layout top(float v) { return this; }
    public Layout right(float v) { return this; }
    public Layout bottom(float v) { return this; }
    public Layout leftPercent(float v) { return this; }
    public Layout topPercent(float v) { return this; }
    public Layout rightPercent(float v) { return this; }
    public Layout bottomPercent(float v) { return this; }
    public Layout marginAll(float v) { return this; }
    public Layout marginHorizontal(float v) { return this; }
    public Layout marginVertical(float v) { return this; }
    public Layout marginLeft(float v) { return this; }
    public Layout marginRight(float v) { return this; }
    public Layout marginTop(float v) { return this; }
    public Layout marginBottom(float v) { return this; }
    public Layout paddingAll(float v) { return this; }
    public Layout paddingHorizontal(float v) { return this; }
    public Layout paddingVertical(float v) { return this; }
    public Layout paddingLeft(float v) { return this; }
    public Layout paddingRight(float v) { return this; }
    public Layout paddingTop(float v) { return this; }
    public Layout paddingBottom(float v) { return this; }
    public Layout paddingLeftPercent(float v) { return this; }
    public Layout paddingRightPercent(float v) { return this; }
    public Layout paddingTopPercent(float v) { return this; }
    public Layout paddingBottomPercent(float v) { return this; }
    public Layout marginLeftPercent(float v) { return this; }
    public Layout marginRightPercent(float v) { return this; }
    public Layout marginTopPercent(float v) { return this; }
    public Layout marginBottomPercent(float v) { return this; }
    public Layout gap(float v) { return this; }
    public Layout gapAll(float v) { return this; }
    public Layout gapRow(float v) { return this; }
    public Layout gapColumn(float v) { return this; }
    public Layout rowGap(float v) { return this; }
    public Layout columnGap(float v) { return this; }
    public Layout display(Object v) { return this; }
    public Layout overflow(Object v) { return this; }
    public Layout aspectRatio(float v) { return this; }
    public Layout direction(Object v) { return this; }
    public Layout setAspectRatioAuto() { return this; }
    public Layout setWidth(float v) { return width(v); }
    public Layout setHeight(float v) { return height(v); }
    public Layout setPosition(float x, float y) { element.setPosition(x, y); return this; }
    public Layout setPosition(org.appliedenergistics.yoga.YogaEdge edge, float value) { return this; }
    public Layout gapAllPercent(float v) { return this; }
    public Layout setMargin(YogaEdge edge, float value) { return this; }
    public Layout setMargin(YogaEdge edge, int value) { return this; }
    public Layout setPadding(YogaEdge edge, float value) { return this; }
    public Layout setGapAll(float v) { return this; }
    public Layout setFlexDirection(Object v) { return this; }
    public Layout setAlignItems(Object v) { return this; }
    public Layout setJustifyContent(Object v) { return this; }
}
