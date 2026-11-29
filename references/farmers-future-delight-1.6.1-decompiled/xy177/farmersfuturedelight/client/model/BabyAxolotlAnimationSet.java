/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelRenderer
 */
package xy177.farmersfuturedelight.client.model;

import net.minecraft.client.model.ModelRenderer;

final class BabyAxolotlAnimationSet {
    static final int ROOT = 0;
    static final int BODY = 1;
    static final int HEAD = 2;
    static final int TOP_GILLS = 3;
    static final int LEFT_GILLS = 4;
    static final int RIGHT_GILLS = 5;
    static final int TAIL = 6;
    static final int RIGHT_FRONT_LEG = 7;
    static final int LEFT_FRONT_LEG = 8;
    static final int RIGHT_HIND_LEG = 9;
    static final int LEFT_HIND_LEG = 10;
    private static final int ROTATION = 0;
    private static final int POSITION = 1;
    private static final int LINEAR = 0;
    private static final int CATMULL_ROM = 1;
    private static final Clip[] CLIPS = new Clip[]{new Clip(2.88f, true, new Channel[]{new Channel(1, 0, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 2.8f, 0.0f, 0.0f, 0.0f, 1.0f}), new Channel(7, 0, new float[]{0.0f, 160.0f, -10.0f, -37.5f, 1.0f}), new Channel(7, 1, new float[]{0.0f, 0.2f, 0.0f, 0.0f, 0.0f}), new Channel(9, 0, new float[]{1.72f, 360.0f, 0.0f, -45.0f, 1.0f}), new Channel(8, 0, new float[]{0.0f, 160.0f, 10.0f, 37.5f, 1.0f}), new Channel(8, 1, new float[]{0.0f, -0.2f, 0.0f, 0.0f, 0.0f}), new Channel(10, 0, new float[]{0.0f, 0.0f, 0.0f, 37.5f, 1.0f}), new Channel(6, 0, new float[]{0.0f, 0.0f, 10.0f, 0.0f, 1.0f, 0.72f, 0.0f, -14.0f, 0.0f, 0.0f, 0.96f, 0.0f, -21.0f, 0.0f, 0.0f, 1.4f, 0.0f, -25.0f, 0.0f, 1.0f, 2.04f, 0.0f, -16.75f, 0.0f, 1.0f, 2.84f, 0.0f, 10.0f, 0.0f, 1.0f}), new Channel(2, 0, new float[]{0.04f, 0.0f, 0.0f, -6.0f, 1.0f, 1.32f, -6.45f, -1.45f, -6.5f, 0.0f, 1.48f, -6.45f, -1.45f, -6.5f, 0.0f, 2.84f, 0.0f, 0.0f, -6.0f, 1.0f}), new Channel(4, 0, new float[]{0.0f, 0.0f, 38.0f, 0.0f, 1.0f, 1.28f, 0.0f, 45.5f, 0.0f, 1.0f, 1.64f, 0.0f, 45.5f, 0.0f, 1.0f, 2.8f, 0.0f, 38.0f, 0.0f, 1.0f}), new Channel(5, 0, new float[]{0.04f, 0.0f, -50.0f, 0.0f, 1.0f, 1.32f, 0.0f, -59.0f, 0.0f, 1.0f, 1.6f, 0.0f, -59.0f, 0.0f, 1.0f, 2.84f, 0.0f, -50.0f, 0.0f, 1.0f}), new Channel(3, 0, new float[]{0.0f, 33.0f, 0.0f, 0.0f, 1.0f, 1.28f, 47.4f, 0.0f, 0.0f, 1.0f, 1.64f, 47.4f, 0.0f, 0.0f, 1.0f, 2.8f, 33.0f, 0.0f, 0.0f, 1.0f})}), new Clip(5.12f, true, new Channel[]{new Channel(1, 0, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 5.12f, 0.0f, 0.0f, 0.0f, 1.0f}), new Channel(1, 1, new float[]{0.0f, 0.0f, 1.5f, 0.0f, 1.0f, 5.12f, 0.0f, 1.5f, 0.0f, 1.0f}), new Channel(7, 0, new float[]{5.04f, 190.0f, -15.0f, -30.0f, 1.0f}), new Channel(7, 1, new float[]{0.0f, 0.3f, 0.0f, 0.5f, 1.0f, 5.12f, 0.3f, 0.0f, 0.5f, 1.0f}), new Channel(9, 0, new float[]{0.0f, 360.0f, 0.0f, -30.0f, 1.0f}), new Channel(9, 1, new float[]{0.0f, 0.18f, 0.0f, 0.0f, 0.0f, 5.12f, 0.18f, 0.0f, 0.0f, 0.0f}), new Channel(8, 0, new float[]{5.04f, 190.0f, 18.0f, 30.0f, 1.0f}), new Channel(8, 1, new float[]{0.0f, -0.1f, 0.0f, 0.5f, 1.0f, 5.12f, -0.1f, 0.0f, 0.5f, 1.0f}), new Channel(10, 0, new float[]{5.04f, 180.0f, 0.0f, 30.0f, 1.0f}), new Channel(10, 1, new float[]{0.0f, -0.2f, 0.0f, 0.0f, 0.0f, 5.12f, -0.2f, 0.0f, 0.0f, 0.0f}), new Channel(6, 0, new float[]{0.04f, 0.0f, -12.0f, 0.0f, 1.0f, 2.56f, 0.0f, 12.0f, 0.0f, 1.0f, 5.12f, 0.0f, -12.0f, 0.0f, 1.0f}), new Channel(4, 0, new float[]{0.0f, 0.0f, 10.0f, 0.0f, 1.0f, 3.12f, 0.0f, -16.0f, 0.0f, 1.0f, 5.12f, 0.0f, 10.0f, 0.0f, 1.0f}), new Channel(5, 0, new float[]{0.0f, 0.0f, -16.0f, 0.0f, 1.0f, 2.08f, 0.0f, 12.0f, 0.0f, 1.0f, 5.12f, 0.0f, -16.0f, 0.0f, 1.0f}), new Channel(3, 0, new float[]{0.0f, 10.0f, 0.0f, 0.0f, 1.0f, 2.56f, -16.0f, 0.0f, 0.0f, 1.0f, 5.12f, 10.0f, 0.0f, 0.0f, 1.0f})}), new Clip(5.2f, true, new Channel[]{new Channel(1, 0, new float[]{0.0f, -8.9f, 0.0f, 0.0f, 1.0f, 2.6f, -2.6f, 0.0f, 0.0f, 1.0f, 5.2f, -8.9f, 0.0f, 0.0f, 1.0f}), new Channel(1, 1, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 2.6f, 0.0f, -0.5f, 0.0f, 1.0f, 5.2f, 0.0f, 0.0f, 0.0f, 1.0f}), new Channel(7, 0, new float[]{0.0f, -5.0f, -20.0f, -55.0f, 1.0f, 2.6f, 1.0f, -20.0f, -65.0f, 1.0f, 5.2f, -5.0f, -20.0f, -55.0f, 1.0f}), new Channel(7, 1, new float[]{0.0f, 0.15f, -0.3391f, 0.0876f, 1.0f}), new Channel(9, 0, new float[]{0.0f, 60.0f, -60.0f, 15.0f, 1.0f, 2.6f, 75.0f, -60.0f, 0.0f, 1.0f, 5.2f, 60.0f, -60.0f, 15.0f, 1.0f}), new Channel(9, 1, new float[]{5.2f, 0.0f, -0.4f, 0.0f, 1.0f}), new Channel(8, 0, new float[]{0.0f, 0.0f, 20.0f, 50.0f, 1.0f, 2.6f, 0.0f, 20.0f, 60.0f, 1.0f, 5.2f, 0.0f, 20.0f, 50.0f, 1.0f}), new Channel(8, 1, new float[]{2.68f, -0.15f, -0.4f, 0.3f, 1.0f}), new Channel(10, 0, new float[]{0.0f, -135.0f, -50.0f, -330.0f, 1.0f, 2.6f, -160.0f, -60.0f, -295.0f, 1.0f, 5.2f, -135.0f, -50.0f, -330.0f, 1.0f}), new Channel(10, 1, new float[]{5.2f, 0.0f, -0.5f, 0.0f, 1.0f}), new Channel(6, 0, new float[]{0.0f, 0.0f, 15.0f, 0.0f, 1.0f, 2.6f, 0.0f, -32.0f, 0.0f, 1.0f, 5.2f, 0.0f, 15.0f, 0.0f, 1.0f}), new Channel(2, 0, new float[]{0.0f, 11.7f, 0.0f, 0.0f, 1.0f, 2.6f, 2.4f, 0.0f, 0.0f, 1.0f, 5.2f, 11.7f, 0.0f, 0.0f, 1.0f}), new Channel(4, 0, new float[]{0.0f, 0.0f, -25.6f, 0.0f, 1.0f, 3.12f, 0.0f, 16.0f, 0.0f, 1.0f, 5.2f, 0.0f, -25.6f, 0.0f, 1.0f}), new Channel(5, 0, new float[]{0.0f, 0.0f, 23.0f, 0.0f, 1.0f, 2.08f, 0.0f, -26.0f, 0.0f, 1.0f, 5.2f, 0.0f, 23.0f, 0.0f, 1.0f}), new Channel(3, 0, new float[]{0.0f, -19.2f, 0.0f, 0.0f, 1.0f, 2.6f, 12.3f, 0.0f, 0.0f, 1.0f, 5.2f, -19.2f, 0.0f, 0.0f, 1.0f})}), new Clip(1.0f, true, new Channel[]{new Channel(1, 0, new float[]{0.0f, 8.0f, 0.0f, 0.0f, 1.0f, 0.24f, 12.0f, 0.0f, 0.0f, 1.0f, 0.68f, -7.5f, 0.0f, 0.0f, 1.0f, 1.0f, 8.0f, 0.0f, 0.0f, 0.0f}), new Channel(1, 1, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.52f, 0.0f, -1.0f, 0.0f, 1.0f, 0.96f, 0.0f, -0.05f, 0.0f, 1.0f}), new Channel(7, 0, new float[]{0.0f, 310.0f, 70.0f, 400.0f, 1.0f, 0.24f, 330.0f, 70.0f, 420.0f, 1.0f, 0.52f, 290.0f, 65.0f, 384.0f, 1.0f, 0.76f, 290.0f, 70.0f, 380.0f, 1.0f, 0.96f, 310.0f, 70.0f, 400.0f, 1.0f}), new Channel(9, 0, new float[]{0.0f, 105.0f, -95.0f, 180.0f, 1.0f, 0.28f, 105.0f, -85.0f, 180.0f, 1.0f, 0.52f, 105.0f, -80.0f, 180.0f, 1.0f, 0.76f, 105.0f, -95.0f, 180.0f, 1.0f, 0.96f, 105.0f, -95.0f, 180.0f, 1.0f}), new Channel(8, 0, new float[]{0.0f, -50.0f, -70.0f, -40.0f, 1.0f, 0.52f, -60.0f, -68.0f, -30.0f, 1.0f, 0.76f, -55.0f, -70.0f, -30.0f, 1.0f, 0.96f, -50.0f, -70.0f, -40.0f, 1.0f}), new Channel(10, 0, new float[]{0.0f, 70.0f, -80.0f, 15.0f, 1.0f, 0.28f, 130.0f, -80.0f, -45.0f, 1.0f, 0.52f, 120.0f, -70.0f, -35.0f, 1.0f, 0.76f, 80.0f, -70.0f, 5.0f, 1.0f, 0.96f, 70.0f, -80.0f, 15.0f, 1.0f}), new Channel(6, 0, new float[]{0.0f, 0.0f, 15.0f, 0.0f, 1.0f, 0.52f, 0.0f, -15.0f, 0.0f, 1.0f, 0.96f, 0.0f, 13.36f, 0.0f, 1.0f}), new Channel(2, 0, new float[]{0.0f, -7.5f, 0.0f, 0.0f, 1.0f, 0.28f, -13.9f, 0.0f, 0.0f, 1.0f, 0.72f, 14.23f, 0.0f, 0.0f, 1.0f, 1.0f, -7.5f, 0.0f, 0.0f, 1.0f}), new Channel(4, 0, new float[]{0.0f, 0.0f, -72.0f, 0.0f, 1.0f, 0.2f, 0.0f, -79.9f, 0.0f, 1.0f, 0.64f, 0.0f, -38.1f, 0.0f, 1.0f, 0.96f, 0.0f, -72.0f, 0.0f, 1.0f}), new Channel(5, 0, new float[]{0.0f, 0.0f, 72.0f, 0.0f, 1.0f, 0.2f, 0.0f, 86.5f, 0.0f, 1.0f, 0.64f, 0.0f, 26.7f, 0.0f, 1.0f, 0.96f, 0.0f, 72.0f, 0.0f, 1.0f}), new Channel(3, 0, new float[]{0.0f, -57.0f, 0.0f, 0.0f, 1.0f, 0.2f, -68.7f, 0.0f, 0.0f, 1.0f, 0.64f, -24.2f, 0.0f, 0.0f, 1.0f, 0.96f, -57.0f, 0.0f, 0.0f, 1.0f})}), new Clip(2.72f, true, new Channel[]{new Channel(1, 0, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 2.72f, 0.0f, 0.0f, 0.0f, 0.0f}), new Channel(7, 0, new float[]{0.0f, 2.5f, 10.0f, -30.0f, 1.0f, 1.32f, 2.5f, -22.5f, -30.0f, 1.0f, 2.72f, 2.5f, 10.0f, -30.0f, 1.0f}), new Channel(7, 1, new float[]{1.92f, 0.5f, 0.0f, 0.8f, 1.0f}), new Channel(9, 0, new float[]{0.0f, 260.0f, -10.0f, 230.0f, 1.0f, 1.32f, 90.0f, -20.0f, 50.0f, 1.0f, 2.72f, 260.0f, -10.0f, 230.0f, 1.0f}), new Channel(9, 1, new float[]{0.0f, 0.5f, 0.0f, 0.0f, 1.0f, 2.72f, 0.5f, 0.0f, 0.0f, 1.0f}), new Channel(8, 0, new float[]{0.0f, -2.5f, 32.5f, 30.0f, 1.0f, 1.32f, -2.5f, -12.0f, 30.0f, 1.0f, 2.72f, -2.5f, 32.5f, 30.0f, 1.0f}), new Channel(8, 1, new float[]{0.0f, -0.5f, 0.0f, 0.7f, 1.0f}), new Channel(10, 0, new float[]{0.0f, -2.5f, -30.0f, 30.0f, 1.0f, 1.32f, 2.5f, 12.0f, 30.0f, 1.0f, 2.72f, -2.5f, -30.0f, 30.0f, 1.0f}), new Channel(10, 1, new float[]{0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 2.72f, -0.5f, 0.0f, 0.0f, 1.0f}), new Channel(6, 0, new float[]{0.0f, 0.0f, -10.0f, 0.0f, 1.0f, 1.32f, 0.0f, 10.0f, 0.0f, 1.0f, 2.72f, 0.0f, -10.0f, 0.0f, 1.0f}), new Channel(2, 0, new float[]{0.0f, 0.0f, -7.5f, 0.0f, 1.0f, 1.32f, 0.0f, 6.7f, 0.0f, 1.0f, 2.72f, 0.0f, -7.5f, 0.0f, 1.0f}), new Channel(4, 0, new float[]{0.0f, 0.0f, 38.1f, 0.0f, 1.0f, 1.08f, 0.0f, 45.6f, 0.0f, 1.0f, 1.44f, 0.0f, 45.6f, 0.0f, 1.0f, 2.72f, 0.0f, 38.1f, 0.0f, 1.0f}), new Channel(5, 0, new float[]{0.0f, 0.0f, -50.0f, 0.0f, 1.0f, 1.08f, 0.0f, -59.0f, 0.0f, 1.0f, 1.36f, 0.0f, -59.0f, 0.0f, 1.0f, 2.72f, 0.0f, -50.0f, 0.0f, 1.0f}), new Channel(3, 0, new float[]{0.0f, 33.0f, 0.0f, 0.0f, 1.0f, 1.08f, 47.4f, 0.0f, 0.0f, 1.0f, 1.44f, 47.4f, 0.0f, 0.0f, 1.0f, 2.72f, 33.0f, 0.0f, 0.0f, 1.0f})}), new Clip(2.04f, true, new Channel[]{new Channel(1, 0, new float[]{0.0f, 0.0f, -5.0f, 6.0f, 1.0f, 1.04f, 0.0f, 5.0f, -4.0f, 1.0f, 2.04f, 0.0f, -5.0f, 6.0f, 1.0f}), new Channel(1, 1, new float[]{0.0f, 0.0f, 1.5f, 0.0f, 1.0f, 2.04f, 0.0f, 1.5f, 0.0f, 1.0f}), new Channel(7, 0, new float[]{0.0f, 0.0f, -15.0f, -30.0f, 1.0f, 0.72f, 0.0f, 9.0f, -30.0f, 1.0f, 1.12f, 0.0f, 13.0f, -24.0f, 1.0f, 1.44f, 0.0f, 9.0f, -30.0f, 1.0f, 2.04f, 0.0f, -15.0f, -30.0f, 1.0f}), new Channel(7, 1, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.96f, 0.4f, 0.0f, 0.0f, 1.0f, 2.04f, 0.0f, 0.0f, 0.0f, 1.0f}), new Channel(9, 0, new float[]{0.0f, 95.0f, -20.0f, 70.0f, 1.0f, 0.68f, 255.0f, -20.0f, 230.0f, 1.0f, 1.12f, 280.0f, -25.0f, 255.0f, 1.0f, 1.52f, 255.0f, -20.0f, 230.0f, 1.0f, 2.04f, 95.0f, -20.0f, 70.0f, 1.0f}), new Channel(9, 1, new float[]{0.0f, 0.5f, 0.0f, 0.0f, 1.0f, 0.96f, 0.5f, 0.0f, 0.0f, 1.0f, 2.04f, 0.5f, 0.0f, 0.0f, 1.0f}), new Channel(8, 0, new float[]{0.0f, -5.0f, -20.0f, 30.0f, 1.0f, 0.72f, 0.0f, 10.0f, 25.0f, 1.0f, 1.44f, 0.0f, 10.0f, 25.0f, 1.0f, 2.04f, -5.0f, -20.0f, 30.0f, 1.0f}), new Channel(8, 1, new float[]{0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 0.96f, 0.0f, 0.0f, 0.0f, 1.0f, 2.04f, -0.5f, 0.0f, 0.0f, 1.0f}), new Channel(10, 0, new float[]{0.0f, 5.0f, 15.0f, 25.0f, 1.0f, 0.72f, -10.0f, -20.0f, 35.0f, 1.0f, 1.44f, -10.0f, -20.0f, 35.0f, 1.0f, 2.04f, 5.0f, 15.0f, 25.0f, 1.0f}), new Channel(10, 1, new float[]{0.0f, -0.7f, 0.0f, 0.0f, 1.0f, 0.96f, -0.4f, 0.0f, 0.0f, 1.0f, 2.04f, -0.7f, 0.0f, 0.0f, 1.0f}), new Channel(6, 0, new float[]{0.0f, 0.0f, 16.5f, 0.0f, 1.0f, 0.56f, 0.0f, 1.12f, 0.0f, 1.0f, 1.44f, 0.0f, 17.5f, 0.0f, 1.0f, 2.04f, 0.0f, 16.5f, 0.0f, 1.0f}), new Channel(2, 0, new float[]{0.0f, 0.0f, 4.0f, -5.8f, 1.0f, 1.04f, 0.0f, -4.0f, 5.0f, 1.0f, 2.04f, 0.0f, 4.0f, -5.8f, 1.0f}), new Channel(4, 0, new float[]{0.0f, 0.0f, -60.0f, 0.0f, 1.0f, 1.24f, 0.0f, -45.0f, 0.0f, 1.0f, 2.04f, 0.0f, -60.0f, 0.0f, 1.0f}), new Channel(5, 0, new float[]{0.0f, 0.0f, 38.0f, 0.0f, 1.0f, 0.64f, 0.0f, 53.0f, 0.0f, 1.0f, 2.04f, 0.0f, 38.0f, 0.0f, 1.0f}), new Channel(3, 0, new float[]{0.0f, -34.0f, 0.0f, 0.0f, 1.0f, 1.04f, -41.5f, 0.0f, 0.0f, 1.0f, 2.04f, -34.0f, 0.0f, 0.0f, 1.0f})}), new Clip(0.04f, false, new Channel[]{new Channel(1, 0, new float[]{0.0f, 0.0f, 0.0f, 30.0f, 1.0f}), new Channel(1, 1, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f}), new Channel(7, 0, new float[]{0.0f, 202.35f, -30.33f, -40.82f, 1.0f}), new Channel(7, 1, new float[]{0.0f, 0.2f, 0.0f, 0.0f, 0.0f}), new Channel(9, 0, new float[]{0.0f, 418.0f, -50.0f, 35.8f, 1.0f}), new Channel(9, 1, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f}), new Channel(8, 0, new float[]{0.0f, 177.0f, 22.76f, 15.9f, 1.0f}), new Channel(8, 1, new float[]{0.0f, -0.2f, 0.0f, 0.0f, 0.0f}), new Channel(10, 0, new float[]{0.0f, 16.4287f, -37.6467f, 16.9822f, 1.0f}), new Channel(10, 1, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f}), new Channel(6, 0, new float[]{0.0f, 0.0f, -18.67f, 0.0f, 0.0f}), new Channel(6, 1, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f}), new Channel(2, 0, new float[]{0.0f, -4.21f, -0.95f, -6.33f, 0.0f}), new Channel(2, 1, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f}), new Channel(4, 0, new float[]{0.0f, 0.0f, 43.21f, 0.0f, 1.0f}), new Channel(4, 1, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f}), new Channel(5, 0, new float[]{0.0f, 0.0f, -55.87f, 0.0f, 1.0f}), new Channel(5, 1, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f}), new Channel(3, 0, new float[]{0.0f, 43.0f, 0.0f, 0.0f, 1.0f}), new Channel(3, 1, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f}), new Channel(0, 0, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f}), new Channel(0, 1, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f})})};

    private BabyAxolotlAnimationSet() {
    }

    static void apply(int animation, float time, float weight, ModelRenderer[] parts) {
        if (animation < 0 || animation >= CLIPS.length || weight <= 0.0f) {
            return;
        }
        Clip clip = CLIPS[animation];
        float elapsed = clip.looping ? time % clip.length : time;
        for (Channel channel : clip.channels) {
            channel.apply(elapsed, weight, parts[channel.part]);
        }
    }

    private static float catmullRom(float alpha, float first, float second, float third, float fourth) {
        return 0.5f * (2.0f * second + (third - first) * alpha + (2.0f * first - 5.0f * second + 4.0f * third - fourth) * alpha * alpha + (3.0f * second - first - 3.0f * third + fourth) * alpha * alpha * alpha);
    }

    private static final class Channel {
        private static final int STRIDE = 5;
        private final int part;
        private final int target;
        private final float[] keyframes;

        private Channel(int part, int target, float[] keyframes) {
            this.part = part;
            this.target = target;
            this.keyframes = keyframes;
        }

        private void apply(float time, float weight, ModelRenderer modelPart) {
            float z;
            float y;
            float x;
            float alpha;
            int upper;
            int count = this.keyframes.length / 5;
            for (upper = 0; upper < count && time > this.value(upper, 0); ++upper) {
            }
            int previous = Math.max(0, upper - 1);
            int next = Math.min(count - 1, previous + 1);
            float previousTime = this.value(previous, 0);
            float nextTime = this.value(next, 0);
            float f = alpha = next == previous ? 0.0f : Math.max(0.0f, Math.min(1.0f, (time - previousTime) / (nextTime - previousTime)));
            if ((int)this.value(next, 4) == 1) {
                int first = Math.max(0, previous - 1);
                int fourth = Math.min(count - 1, next + 1);
                x = BabyAxolotlAnimationSet.catmullRom(alpha, this.value(first, 1), this.value(previous, 1), this.value(next, 1), this.value(fourth, 1));
                y = BabyAxolotlAnimationSet.catmullRom(alpha, this.value(first, 2), this.value(previous, 2), this.value(next, 2), this.value(fourth, 2));
                z = BabyAxolotlAnimationSet.catmullRom(alpha, this.value(first, 3), this.value(previous, 3), this.value(next, 3), this.value(fourth, 3));
            } else {
                x = this.value(previous, 1) + (this.value(next, 1) - this.value(previous, 1)) * alpha;
                y = this.value(previous, 2) + (this.value(next, 2) - this.value(previous, 2)) * alpha;
                z = this.value(previous, 3) + (this.value(next, 3) - this.value(previous, 3)) * alpha;
            }
            if (this.target == 0) {
                float radians = (float)Math.PI / 180 * weight;
                modelPart.field_78795_f += x * radians;
                modelPart.field_78796_g += y * radians;
                modelPart.field_78808_h += z * radians;
            } else {
                modelPart.field_78800_c += x * weight;
                modelPart.field_78797_d -= y * weight;
                modelPart.field_78798_e += z * weight;
            }
        }

        private float value(int frame, int component) {
            return this.keyframes[frame * 5 + component];
        }
    }

    private static final class Clip {
        private final float length;
        private final boolean looping;
        private final Channel[] channels;

        private Clip(float length, boolean looping, Channel[] channels) {
            this.length = length;
            this.looping = looping;
            this.channels = channels;
        }
    }
}

